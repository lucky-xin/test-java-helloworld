# @author Luchaoxin
# @version V 1.0.3
#  构建springboot项目镜像通用Dockerfile

FROM bellsoft/liberica-openjdk-alpine:17

LABEL maintainer="chaoxin.lu"

# 定义构建参数
ARG TZ
ARG JAR_FILE
ARG APPLICATION_NAME

# 设置时区
ENV TZ=Asia/Shanghai
ENV LOG_DIR=/var/log/xyz-cloud/${APPLICATION_NAME}
ENV HEAP_SIZE=128M
ENV MAX_DIRECT_MEMORY_SIZE=64m

# 配置时区
RUN ln -sf /usr/share/zoneinfo/${TZ} /etc/localtime \
    && echo "${TZ}" > /etc/timezone

# 工作目录
WORKDIR /xyz-cloud/

# 复制项目的 JAR 文件到容器中
COPY target/${JAR_FILE} ./app.jar

# 设置 Java 启动参数
ENV JAVA_OPTS ${JAVA_OPTS:--Xms${HEAP_SIZE} \
    -Xmx${HEAP_SIZE} \
    -XX:MaxDirectMemorySize=${MAX_DIRECT_MEMORY_SIZE} \
    -Xss256k \
    -XX:+UseZGC \
    -XX:+HeapDumpOnOutOfMemoryError \
    -XX:HeapDumpPath=${LOG_DIR}/heapdump.hprof  \
    -XX:+UseCompressedOops}

# 使用 JSON 语法来指定 ENTRYPOINT，避免使用 shell 语法
ENTRYPOINT ["java", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "${JAVA_OPTS}", \
    "${JVM_PERFORMANCE_OPTS}", \
    "${ADD_OPTIONS}", \
    "-jar", "./app.jar"]