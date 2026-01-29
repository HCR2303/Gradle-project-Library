# --- 1. LA IMAGEN BASE ---
FROM eclipse-temurin:24-jre-alpine

# --- 2. EL DIRECTORIO DE TRABAJO ---
WORKDIR /app

# --- 3. LA COPIA (¡La parte importante!) ---
COPY /application/build/libs/application-all.jar app.jar

EXPOSE 8080

# --- 4. EL COMANDO DE EJECUCIÓN ---
ENTRYPOINT ["java", "-jar", "app.jar"]