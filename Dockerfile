FROM dragonwell-registry.cn-hangzhou.cr.aliyuncs.com/dragonwell/dragonwell:17-centos
EXPOSE 8733

ADD example-springboot.jar example-springboot.jar
ENTRYPOINT ["sh","-c","java -server -Xmx1024m -Xms1024m -XX:MetaspaceSize=256m -XX:MaxMetaspaceSize=512m -XX:+UseGCOverheadLimit -XX:+UseG1GC -XX:InitiatingHeapOccupancyPercent=40 -XX:+ParallelRefProcEnabled -XX:+HeapDumpOnOutOfMemoryError -XX:+ExitOnOutOfMemoryError -XX:MaxGCPauseMillis=300 -XX:HeapDumpPath=./logs/heapdump -Xlog:gc*:file=./logs/example-springboot-gc.log:tags,time,uptime,level -jar /example-springboot.jar"]