FROM openjdk:21-jdk-slim AS builder
WORKDIR /app

# Копируем Gradle-файлы из корня
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Копируем gradle wrapper и его кэш (если есть)
COPY gradle/wrapper gradle/wrapper
COPY gradle/wrapper/gradle-wrapper.jar gradle/wrapper/
COPY gradle/wrapper/gradle-wrapper.properties gradle/wrapper/

# Копируем модули (из корня проекта)
COPY common common
COPY user-service user-service

# Даем права и качаем зависимости
RUN chmod +x gradlew
#RUN ./gradlew dependencies --no-daemon
RUN ./gradlew :user-service:build -x test --no-daemon

# Копируем исходники user-service из правильного места!
#COPY user-service/src src

# Собираем проект
#RUN ./gradlew :user-service:build -x test --no-daemon

# Финальный образ
FROM gradle:8.14.4-jdk21
WORKDIR /app
COPY --from=builder /app/user-service/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]