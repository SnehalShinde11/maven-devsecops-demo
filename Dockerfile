
# Stage 1: Build stage
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration first for dependency caching
COPY pom.xml .

RUN mvn dependency:go-offline

# Copy application source
COPY src ./src

# Build executable JAR and run tests
RUN mvn clean package -DskipTests=false


# Stage 2: Runtime stage
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Create non-root application user
RUN useradd --system --uid 10001 --no-create-home appuser

# Copy only the executable JAR from build stage
COPY --from=build /app/target/maven-devsecops-demo-1.0-SNAPSHOT.jar app.jar

# Run as non-root user
USER 10001

# Start application
ENTRYPOINT ["java", "-jar", "app.jar"]

