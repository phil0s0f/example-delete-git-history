# example-delete-git-history — CRUD Demo

Учебный REST-проект на Spring Boot: простое CRUD-приложение для управления задачами
(`Task`). Данные хранятся во встроенной in-memory базе H2, поэтому приложение запускается
без внешней инфраструктуры и Docker.

Репозиторий изначально создавался для отработки удаления истории git, а теперь используется
как демонстрационный Spring Boot-проект.

## Стек

| Компонент | Версия / реализация |
| --- | --- |
| Java | 25 (LTS) |
| Spring Boot | 4.2.0 |
| Spring Framework | 7 |
| Сборка | Maven (Maven Wrapper `./mvnw`) |
| Web | Spring MVC (`spring-boot-starter-webmvc`) |
| Persistence | Spring Data JPA + Hibernate 7 |
| База данных | H2 (in-memory) |
| Валидация | Jakarta Bean Validation |
| JSON | Jackson 3 |
| Наблюдаемость | Spring Boot Actuator |
| Тесты | JUnit Jupiter, AssertJ, MockMvc |

## Требования

- JDK 25 (проверьте: `java -version`).
- Maven устанавливать не нужно — используется wrapper `./mvnw`.

Если JDK 25 установлен, но не является версией по умолчанию, укажите его через `JAVA_HOME`:

```bash
export JAVA_HOME=/path/to/jdk-25
```

## Запуск

```bash
./mvnw spring-boot:run
```

Приложение стартует на `http://localhost:8080`.

Проверка состояния:

```bash
curl -fsS localhost:8080/actuator/health
# {"groups":["liveness","readiness"],"status":"UP"}
```

Консоль H2: <http://localhost:8080/h2-console>

| Параметр | Значение |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:cruddb` |
| User | `sa` |
| Password | пустой |

База in-memory: данные исчезают при перезапуске приложения.

## REST API

Базовый путь: `/api/tasks`.

| Метод | Путь | Описание | Успешный ответ |
| --- | --- | --- | --- |
| `GET` | `/api/tasks` | Список задач | `200 OK` |
| `GET` | `/api/tasks/{id}` | Задача по id | `200 OK` / `404 Not Found` |
| `POST` | `/api/tasks` | Создать задачу | `201 Created` + `Location` |
| `PUT` | `/api/tasks/{id}` | Полностью обновить задачу | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/tasks/{id}` | Удалить задачу | `204 No Content` / `404 Not Found` |

Тело запроса для `POST`/`PUT`:

```json
{
  "title": "Написать README",
  "description": "Описать стек и запуск проекта",
  "done": false
}
```

`title` обязателен (не пустой, до 100 символов), `description` — до 500 символов.

Пример:

```bash
curl -X POST localhost:8080/api/tasks \
  -H 'Content-Type: application/json' \
  -d '{"title":"Demo task","description":"Created via API","done":false}'

curl localhost:8080/api/tasks
```

Ошибки возвращаются в формате `ProblemDetail` (RFC 9457). Ошибки валидации содержат
дополнительное поле `errors` с сообщениями по полям.

## Тесты

```bash
./mvnw verify
```

Интеграционные тесты поднимают контекст приложения, используют H2 и проверяют полный
CRUD-сценарий, валидацию и обработку `404`.

## Структура

```text
pom.xml                         Maven-сборка
mvnw, mvnw.cmd, .mvn/           Maven Wrapper
src/main/java/com/example/crud/
  CrudDemoApplication.java      точка входа
  task/                         entity, repository, service, DTO, controller, error handler
src/main/resources/
  application.properties        H2, JPA и Actuator
src/test/java/                  интеграционные тесты
```

## Примечания

- Схема БД для демо генерируется Hibernate (`spring.jpa.hibernate.ddl-auto=update`).
  Для production используйте миграции (Flyway/Liquibase) и внешнюю БД.
- `spring.jpa.open-in-view=false` — доступ к данным только внутри сервисного слоя.
- Actuator по умолчанию публикует только `health` и `info`.

## AI-навыки проекта

Project-level OpenCode-навыки лежат в `.opencode/skills/` и загружаются по требованию.

| Skill | Назначение |
| --- | --- |
| `java-springboot` | Код приложения: контроллеры, валидация, `ProblemDetail`, Spring Data, конфигурация |
| `create-spring-boot-java-project` | Скаффолдинг нового Boot-проекта через start.spring.io |
| `spring-boot-testing` | Стратегия тестов: слайсы, Testcontainers, `@MockitoBean`, JUnit, AssertJ |
| `java-testcontainers` | Паттерны Testcontainers 2.x |
| `spring-security` | Spring Security 6/7: filter chain, method security, OAuth2/OIDC |
| `spring-observability` | Actuator, Micrometer, OpenTelemetry, структурные логи |
| `java-hibernate-jpa` | Hibernate/JPA: N+1, lazy loading, id, каскады, блокировки |
| `spring-boot-4-migration` | Явная миграция Spring Boot 3.x → 4.0 |

Источник: [github/awesome-copilot](https://github.com/github/awesome-copilot) (`skills/*`),
лицензия MIT. См. `.opencode/skills/SOURCES.txt` и
`.opencode/skills/LICENSE-awesome-copilot.txt`.
