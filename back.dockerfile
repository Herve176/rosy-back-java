# Use the Maven base image with OpenJDK 17 to build the application
FROM maven:3.8.4-openjdk-17-slim AS builder

# Copy file in container
COPY . /app/

# Set the working directory
WORKDIR /app/

# Build the application with Maven
RUN mvn -Dmaven.test.skip=true -B package --file pom.xml

# Use a lightweight image with Java 17 to run the application
FROM openjdk:17-alpine

# Create a directory for the application
WORKDIR /app

# Copy the built JAR into the container and rename
COPY --from=builder /app/target/linker.jar /app/linker.jar

# Expose the port the application will listen on
EXPOSE 8080

# Command to run when the container starts
CMD ["java", "-jar", "linker.jar"]
