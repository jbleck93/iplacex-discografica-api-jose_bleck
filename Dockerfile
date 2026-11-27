# Imagen para compilar el proyecto
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY . .

# Generar el archivo JAR
RUN chmod +x gradlew
RUN ./gradlew clean bootJar --no-daemon

# Imagen para ejecutar la aplicacion
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiar el JAR generado
COPY --from=build /app/build/libs/discografia-1.jar app.jar

# Puerto de la aplicacion
EXPOSE 8080

# Iniciar Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]