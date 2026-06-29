# ==========================================
# Stage 1: Build stage
# ==========================================
FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /app

# Copy gradle wrapper and build files first to cache dependencies
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Grant execution permissions for the gradle wrapper
RUN chmod +x gradlew

# Download dependencies (improves build caching)
RUN ./gradlew dependencies --no-daemon

# Copy source code and build the application JAR
COPY src src
RUN ./gradlew bootJar -x test --no-daemon

# Find the built JAR and rename it to a consistent name
RUN mv build/libs/*.jar build/libs/app.jar

# ==========================================
# Stage 2: Runtime stage
# ==========================================
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Create a non-privileged system user for security
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

# Copy only the compiled JAR from the build stage
COPY --from=build /app/build/libs/app.jar app.jar

# Expose port (defaulting to 8080)
EXPOSE 8080

# Environment variables setup
ENV PORT=8080
ENV SPRING_PROFILES_ACTIVE=prod

# Run the app. Use sh -c to resolve the $PORT environment variable dynamically
# (useful for platforms like Render/Railway/Fly.io that inject a custom PORT)
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -Djava.security.egd=file:/dev/./urandom -jar app.jar"]
