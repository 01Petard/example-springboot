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
        gitParameter branch: '', branchFilter: 'origin/(.*)', defaultValue: 'main', description: 'Account-service Branch', name: 'codeBranch', quickFilterEnabled: true, selectedValue: 'NONE', sortMode: 'NONE', tagFilter: '', type: 'PT_BRANCH', useRepository: 'https://gitlab.airdoc.com/tsemo/mpd_bes.git'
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
                docker build -t $DOCKERREIG_SERVICEIP/airdoc/example-springboot:prod_1.0.$BUILD_NUMBER .
                docker login --username=${BITBUCKET_COMMON_CREDS_USR} --password=${BITBUCKET_COMMON_CREDS_PSW} $DOCKERREIG_SERVICEIP
                docker push $DOCKERREIG_SERVICEIP/airdoc/example-springboot:prod_1.0.$BUILD_NUMBER
                '''
            }
        }
        stage('Deploy') {
            steps {
                sshagent(['2a39ee4d-7ee4-4a93-a67f-95cd8a959a7b']) {
                    sh '''
                    ansible prod -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker login --username=${BITBUCKET_COMMON_CREDS_USR} --password=${BITBUCKET_COMMON_CREDS_PSW} $DOCKERREIG_SERVICEIP && docker pull $DOCKERREIG_SERVICEIP/airdoc/example-springboot:prod_1.0.$BUILD_NUMBER"
                    ansible prod -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker rm -f example-springboot || true"
                    ansible prod -i deploy/hosts --private-key=${jenkinsKeyfile} -m shell -a "docker run --privileged=true --network host --cap-add=SYS_PTRACE -it -d \
                        -e SPRING_PROFILES_ACTIVE=prod \
                        -e ENV=PRO \
                        -v /data/logs/example-springboot:/logs \
                        -v /etc/timezone:/etc/timezone:ro \
                        -v /etc/localtime:/etc/localtime:ro \
                        --name example-springboot \
                        --restart=always \
                        -p 8733:8733 \
                        $DOCKERREIG_SERVICEIP/airdoc/example-springboot:prod_1.0.$BUILD_NUMBER"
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
