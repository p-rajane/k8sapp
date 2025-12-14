FROM openjdk:17.0.1-jdk-slim
COPY target/app-0.0.1-SNAPSHOT.jar app-0.0.1-SNAPSHOT.jar
ENTRYPOINT [ "java","-jar","app-0.0.1-SNAPSHOT.jar" ]