
FROM eclipse-temurin:21-jdk-jammy

RUN groupadd -r appuser && useradd -r -g appuser appuser

WORKDIR /app

COPY target/Inventory_Management_System-0.0.1-SNAPSHOT.jar .

RUN chown appuser:appuser Inventory_Management_System-0.0.1-SNAPSHOT.jar

USER appuser

EXPOSE 8080

CMD ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "Inventory_Management_System-0.0.1-SNAPSHOT.jar"]