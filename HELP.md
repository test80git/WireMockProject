# Getting Started WireMockProject

## 📦 **Мультимодульный проект Java Spring + Gradle**

### **Структура проекта**
```
my-project/
├── settings.gradle
├── build.gradle (родительский)
├── common/
│   ├── build.gradle
│   └── src/main/java/...
├── user-service/
│   ├── build.gradle
│   └── src/main/java/...
└── order-service/
│   ├── build.gradle
    └── src/main/java/...
```

---

## 📝 **1. settings.gradle (корень проекта)**
```gradle
rootProject.name = 'my-project'
include 'common'
include 'user-service'
include 'order-service'
```

---

## 📝 **2. Родительский build.gradle (корень)**
```gradle
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.2.0' apply false
    id 'io.spring.dependency-management' version '1.1.0'
}
```

---

## 📝 **3. common/build.gradle (общий модуль)**
```gradle
plugins {
    id 'java-library'  // вместо 'java'
}

dependencies {
    api 'org.springframework.boot:spring-boot-starter-data-jpa'  // api = видно зависимым модулям
    
    // общие DTO, утилиты, конфиги
}
```

---

## 📝 **4. user-service/build.gradle   order-service/build.gradle**
```gradle
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.5.11'
    id 'io.spring.dependency-management' version '1.1.7'
}

group = 'ru.kuz'
version = '0.0.1'
description = 'WireMockProject'

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

configurations {
    compileOnly {
        extendsFrom annotationProcessor
    }
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'

    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}

tasks.named('test') {
    useJUnitPlatform()
}

```

---

---

## 🚀 **Основные команды**

```bash
# Сборка всего проекта
./gradlew build

# Сборка конкретного модуля
./gradlew :user-service:build

# Запуск user-service
./gradlew :user-service:bootRun

# Очистка
./gradlew clean
```

---

## 📌 **Ключевые моменты**

| Файл | Назначение |
|------|------------|
| `settings.gradle` | Список модулей |
| Родительский `build.gradle` | Общие настройки для всех |
| `common/build.gradle` | Общий код (DTO, утилиты) |
| `*/build.gradle` | Специфичные для сервиса зависимости |

**Важно:** В `common` используйте `java-library` и `api` для зависимостей, которые должны быть видны в `user-service` и `order-service`.