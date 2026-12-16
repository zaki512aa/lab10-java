# Лабораторная работа № 9. Многопоточность в Java


**Автор:** Александр Синяков  
**Группа:** КБ-251

## Требования
- JDK 25 LTS
- Apache Maven 3.9+

## Сборка проекта

Выполняется из корневой директории репозитория (где лежит `pom.xml`):

```bash
mvn clean compile
```

## Запуск заданий

### Задание № 1 — Создание потоков (`Thread` и `Runnable`)

Запуск через `java`:
```bash
java -cp target/classes ru.kb251.lab9.task1.MainTask1
```

Сборка и запуск одной командой через Maven:
```bash
mvn compile exec:java -Dexec.mainClass="ru.kb251.lab9.task1.MainTask1"
```

### Задание № 2 — Producer–Consumer: склад обуви (`wait()` / `notifyAll()`)

Запуск через `java`:
```bash
java -cp target/classes ru.kb251.lab9.task2.MainTask2
```

Сборка и запуск одной командой через Maven:
```bash
mvn compile exec:java -Dexec.mainClass="ru.kb251.lab9.task2.MainTask2"
```

### Задание № 3 — Склад обуви с использованием `ExecutorService`

Запуск через `java`:
```bash
java -cp target/classes ru.kb251.lab9.task3.MainTask3
```

Сборка и запуск одной командой через Maven:
```bash
mvn compile exec:java -Dexec.mainClass="ru.kb251.lab9.task3.MainTask3"
```