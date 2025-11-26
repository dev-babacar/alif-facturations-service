FROM openjdk:11
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} alif-paiements-service-snapshot.jar
ENTRYPOINT ["java","-jar","alif-paiements-service-snapshot.jar"]
EXPOSE 8091