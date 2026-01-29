# Step 1: Use an official OpenJDK as a parent image
FROM openjdk:21-jdk-slim

# Step 2: Set the working directory
WORKDIR /app

# Step 3: Copy the jar file from the Maven build
COPY target/crud-auth-0.0.1-SNAPSHOT.jar app.jar

# Step 4: Expose the port the app will run on
EXPOSE 8080

# Step 5: Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]

ENV SPRING_PROFILES_ACTIVE=docker