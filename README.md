# Практическая работа № 7 — Игры, вариант 9

Откройте pom.xml как проект в IntelliJ IDEA. Выберите JDK 21 (или 25). Дождитесь импорта Maven. Запуск: Main.java.

Перед сдачей выполните в терминале с Maven или через окно Maven в IDEA:

```sh
mvn spotless:apply checkstyle:check test
mvn spotless:check
```

Пять тестов JUnit 5 находятся в Practice7Test.java. Проверяются LIFO, пустой стек, PECS, максимум и Pair.

Настройки инструментов взяты из https://github.com/yusukhobok/java-course-students/blob/main/resources/quality-tools.md . Код без package, как в исходной работе. JDK 21 выбран из допустимых в методичке. Основной код проверен javac; Maven-проверки необходимо выполнить локально, поскольку в среде подготовки Maven и доступ к зависимостям отсутствуют.
