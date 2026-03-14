pipeline {
    agent {
        node {
            label "prod-work1-vm"
        }
    }
    tools {
        maven "maven-3.9.5"
        jdk "jdk17"
    }
    environment {
        BITBUCKET_COMMON_CREDS = credentials('32cfa91b-a09e-404c-a020-037d0dfda80f')
        DOCKERREIG_SERVICEIP = 'registry.cn-beijing.aliyuncs.com'
        GIT_REPOSITORY = 'https://gitlab.airdoc.com/tsemo'
    }
    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }
    parameters {
        gitParameter branch: '', branchFilter: 'origin/(.*)', defaultValue: 'test', description: 'Account-service Branch', name: 'codeBranch', quickFilterEnabled: true, selectedValue: 'NONE', sortMode: 'NONE', tagFilter: '', type: 'PT_BRANCH', useRepository: 'https://gitlab.airdoc.com/tsemo/mpd_bes.git'
    }

    stages {
        stage('Initialize') {
            steps {
                echo "PATH = ${M2_HOME}/bin:${PATH}"
                echo "M2_HOME = /opt/maven"
            }
        }
        stage("Pull Code from Gitlab") {
            steps {
                git branch: "${params.codeBranch}", credentialsId: '550e15c8-32e5-47fb-9ddf-e0e6eee8c2ac', url: "${GIT_REPOSITORY}/mpd_bes.git"
            }
        }
        stage("Build Docker Image and Push") {
            steps {
                sh '''
                mvn -B -DskipTests clean package
                cp target/*.jar example-springboot.jar
                docker build -t $DOCKERREIG_SERVICEIP/airdoc/example-springboot:test_1.0.$BUILD_NUMBER .
                docker login --username=${BITBUCKET_COMMON_CREDS_USR} --password=${BITBUCKET_COMMON_CREDS_PSW} $DOCKERREIG_SERVICEIP
                docker push $DOCKERREIG_SERVICEIP/airdoc/example-springboot:test_1.0.$BUILD_NUMBER
                '''
            }
        }
        stage('Deploy') {
            steps {
                sshagent(['20242b58-bf74-4422-8eb5-380dd668b19f']) {
                    sh '''
                    ansible test -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker login --username=${BITBUCKET_COMMON_CREDS_USR} --password=${BITBUCKET_COMMON_CREDS_PSW} $DOCKERREIG_SERVICEIP && docker pull $DOCKERREIG_SERVICEIP/airdoc/example-springboot:test_1.0.$BUILD_NUMBER"
                    ansible test -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker rm -f example-springboot || true"
                    ansible test -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker run --privileged=true --network host --cap-add=SYS_PTRACE -it -d \
                        -e SPRING_PROFILES_ACTIVE=test \
                        -e ENV=DEV \
                        -e DB_HOST=127.0.0.1 \
                        -e DB_NAME=vt_test \
                        -e DB_PORT=3306 \
                        -e DB_PWD=mxU8SjqCFY2191r \
                        -e DB_USER=root \
                        -e REDIS_DB=10 \
                        -e REDIS_HOST=r-2zeg67b8ighzxwmrtxpd.redis.rds.aliyuncs.com \
                        -e REDIS_PORT=6379 \
                        -e REDIS_PWD=owenSi#nowi \
                        -v /data/logs/example-springboot:/logs \
                        -v /etc/timezone:/etc/timezone:ro \
                        -v /etc/localtime:/etc/localtime:ro \
                        --restart=always \
                        --name example-springboot \
                        -p 8733:8733 \
                        $DOCKERREIG_SERVICEIP/airdoc/example-springboot:test_1.0.$BUILD_NUMBER"
                    '''
                }
            }
        }
        stage("Test") {
            steps {
                sh '''
                echo 'Test'
                '''
            }
        }
    }
    post {
        success {
            sh '''
            echo success
            '''
        }
        failure {
            sh '''
            echo failure
            '''
        }
    }
}