# Билдер-стадия
FROM openjdk:21-jdk-slim AS builder
#FROM gradle:8.14.4-jdk21 AS builder
WORKDIR /app

# Копируем только Gradle-файлы для кэширования зависимостей
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Копируем gradle wrapper и его кэш (если есть)
COPY gradle/wrapper gradle/wrapper
COPY gradle/wrapper/gradle-wrapper.jar gradle/wrapper/
COPY gradle/wrapper/gradle-wrapper.properties gradle/wrapper/

# Копируем модуль common (он нужен для сборки user-service)
COPY common common
COPY order-service order-service

# Даем права на выполнение и скачиваем зависимости
RUN chmod +x gradlew
RUN ./gradlew :order-service:build -x test --no-daemon

# Финальный образ
FROM openjdk:21-jdk-slim
WORKDIR /app

# Копируем собранный jar из билдера
COPY --from=builder /app/order-service/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]