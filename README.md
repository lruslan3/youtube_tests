# YouTube UI Tests

**Примітка:** Readme сформовано за допомогою ШІ. (тільки readme !)

## Стек технологій

- **Java 21**
- **Selenium WebDriver 4.27.0**
- **TestNG 7.10.2**
- **Lombok 1.18.30**
- **Maven**

## Структура проєкту

```
src/test/java/
├── baseСlasses/          # Базові класи (BasePage, TestInit)
├── pages/                # Page Object Model класи
│   ├── HomePage.java
│   ├── ResultsPage.java
│   ├── VideoPage.java
│   └── ChannelPage.java
├── tests/                # Тестові сценарії
│   └── YouTubeTest.java
├── enums/                # Enum для текстових констант
│   └── YouTubeTestTexts.java
└── utills/               # Утиліти
    ├── RandomValue.java
    └── UrlsReader.java
```

## Запуск тестів

```bash
mvn clean test
```

## Тестові сценарії

1. **testSearchAndClickSecondVideo** — Пошук та перехід до другого відео
2. **testSearchAndSubscribeToChannel** — Пошук, перехід на канал та спроба підписки

## Особливості

- Page Object Model (POM)
- Fluent API для ланцюжкових методів
- Явні очікування (Explicit Waits)
- Централізовані текстові константи через enum
- Випадкова генерація пошукових запитів (2-4 цифри)
