FROM eclipse-temurin:17
COPY target/jenkins3.jar jenkins3.jar
CMD ["java","-jar","jenkins3.jar"]