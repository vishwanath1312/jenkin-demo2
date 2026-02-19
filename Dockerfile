FROM eclipse-temurin:17-jdk AS build
EXPOSE 8086
ADD target/jenkin-docker-demo2.jar jenkin-docker-demo2.jar
ENTRYPOINT ["java","-jar","jenkin-docker-demo2.jar"]