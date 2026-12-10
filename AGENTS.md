# AGENTS.md

Инструкции для AI-агентов, работающих в этом репозитории. Читать целиком перед первой задачей.

## 1. Что это за проект

`example-delete-git-history` — учебный/демонстрационный репозиторий (изначально создан для
отработки удаления истории git), который развивается как **Spring Boot приложение**.

Текущее состояние: работает демонстрационное CRUD-приложение для сущности `Task`
(`src/main/java/com/example/crud`). Что уже есть:

- REST API `/api/tasks`: список, чтение по id, создание, полное обновление, удаление.
- Spring Data JPA + встроенная H2 in-memory; схема генерируется Hibernate.
- Bean Validation для входных DTO и ошибки в формате `ProblemDetail` (RFC 9457).
- Actuator (`health`, `info`) и H2 console (`/h2-console`).
- Интеграционные тесты MockMvc: CRUD-сценарий, валидация, `404` (всего 4 теста).

Чего пока нет: Spring Security, внешней БД и миграций, Testcontainers, фронтенда. Добавлять их
только по явной задаче пользователя.

Точка входа — `com.example.crud.CrudDemoApplication`, бизнес-код — пакет `task`. При расхождении
фактического кода с этим файлом — **источник истины это код и `pom.xml`**, а этот файл нужно
обновить.

## 2. Зафиксированный технологический стек (не менять без явного указания пользователя)

| Параметр | Значение |
| --- | --- |
| Spring Boot | **4.2.0** (Spring Framework 7, Jackson 3, Jakarta EE 11, Hibernate 7) |
| Java | **25** (LTS), `<java.version>25</java.version>` |
| Сборка | **Maven** (`pom.xml`, Maven Wrapper `./mvnw`, Maven 3.10.2) |
| Web | Spring MVC (`spring-boot-starter-webmvc`, не `-web`) |
| Persistence | Spring Data JPA + Hibernate 7 |
| БД | H2 in-memory `jdbc:h2:mem`, база `cruddb`; PostgreSQL — только при переходе на внешнюю БД |
| JSON | Jackson 3 (`tools.jackson.*`) |
| Валидация | Jakarta Bean Validation |
| Наблюдаемость | Spring Boot Actuator (`health`, `info`) |
| Тесты | JUnit Jupiter + AssertJ + MockMvc; Testcontainers 2.x — при появлении внешней БД |

Правила:

- Версии Spring Boot и Java фиксированы: не повышать и не понижать их самостоятельно, не
  использовать `latest`, `RELEASE`, SNAPSHOT/milestone-версии.
- Spring-managed зависимости (Hibernate, Jackson, Testcontainers, JDBC-драйверы, JUnit) — **без
  `<version>`**, версии берутся из `spring-boot-dependencies` BOM.
- Сборка только Maven; Gradle-файлы не добавлять.
- Spring Boot 4: web-стартер — `spring-boot-starter-webmvc` (не `-web`), у каждой технологии свой
  `*-test` стартер, Jackson 3 (`tools.jackson.*`), аннотации тестов в новых пакетах
  (`org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest`), `@MockitoBean`/`@MockitoSpyBean`
  вместо `@MockBean`/`@SpyBean`.
- Java 25: использовать `record`, `sealed`, pattern matching, virtual threads где уместно; не
  использовать preview-фичи без явного согласования.
- Секреты (`.env`, пароли, токены, ключи) не читать, не печатать и не коммитить; только переменные
  окружения и `.env.sample`.
- В этом окружении `java` в PATH — 21, а проект требует 25. Для сборки и тестов задавать
  `JAVA_HOME=/opt/idea/jbr` (JDK 25 с `javac`); `/usr/lib/jvm/java-25-openjdk-amd64` — только JRE,
  подходит для запуска jar, но не для компиляции.
- Существующий проект не перегенерировать. Скаффолдинг нового — только по явному запросу через
  start.spring.io с параметрами `type=maven-project`, `bootVersion=4.2.0.RELEASE`, `javaVersion=25`.
  После генерации проверить parent version в `pom.xml`: в Maven Central версия называется `4.2.0`,
  а не `4.2.0.RELEASE`.

## 3. Структура репозитория

```
pom.xml                  # Maven-сборка
mvnw, mvnw.cmd, .mvn/    # Maven Wrapper
src/main/java            # приложение (com.example.crud, пакет task)
src/main/resources       # application.properties (H2, JPA, Actuator)
src/test/java            # интеграционные тесты MockMvc
.opencode/skills/        # project-level навыки (8 шт., из github/awesome-copilot, MIT)
.serena/                 # конфигурация Serena + memories (agent notes)
README.md                # описание проекта, стека, API и навыков
AGENTS.md                # этот файл
```

Не индексировать и не читать без необходимости: `.git/`, `.idea/`, `target/`, `~/.m2`,
`node_modules/`. Мусорные и сгенерированные файлы не редактировать.

## 4. Навыки (skills)

Навыки загружаются по требованию через инструмент `skill` по ID, когда задача совпадает с их
описанием. **Одновременно держать активным минимум навыков**: сначала определить тип задачи, затем
загрузить ровно один профильный навык (второй — только если задача действительно на стыке тем).

Для текущего проекта типовые маршруты:

- контроллер, сервис, DTO, валидация, конфигурация, CRUD → `java-springboot`;
- сущности, маппинг, JPQL, N+1, транзакции на уровне JPA → `java-hibernate-jpa`;
- тесты и тестовые слайсы → `spring-boot-testing`;
- Security/Observability подключать соответствующим навыком только при добавлении этих технологий.

`create-spring-boot-java-project` в существующем проекте не запускать. `spring-boot-4-migration`
не применять: проект уже на 4.2.0.

### 4.1 Project-level навыки (`.opencode/skills/`)

| Навык | Когда применять | Когда НЕ применять |
| --- | --- | --- |
| `java-springboot` | Написание и ревью кода приложения: контроллеры, валидация, `ProblemDetail`, Spring Data JPA/JDBC, `RestClient`/HTTP interfaces, `@ConfigurationProperties`, Kafka/AMQP, кэширование, планировщик, virtual threads, AOT/старт | Скаффолдинг нового проекта; тесты; конфигурация Security; observability; миграция версий |
| `create-spring-boot-java-project` | Единожды при генерации/пересоздании каркаса проекта (start.spring.io), добавлении базовых зависимостей и Docker-обвязки | В существующем проекте с `pom.xml` — не перегенерировать; не использовать для апгрейда версий |
| `spring-boot-testing` | Выбор и написание тестов Spring Boot: unit/слайсы (`@WebMvcTest`, `@DataJpaTest`), `@ServiceConnection`, Failsafe, `@MockitoBean`, структура тестов | Чистая механика Testcontainers без Spring; тесты не на Spring Boot |
| `java-testcontainers` | Жизненный цикл контейнеров, singleton/reuse, wait strategies, сети, init-скрипты, Docker Compose, CI, проблемы Docker/Podman | Когда нужен именно Spring-слайс/`@ServiceConnection` — тогда `spring-boot-testing` |
| `spring-security` | `SecurityFilterChain` (lambda DSL), method security, OAuth2 resource server/JWT, OIDC login, CSRF/CORS, `PasswordEncoder`, заголовки, защита Actuator, security-тесты | Общая бизнес-логика и REST без аспектов безопасности |
| `spring-observability` | Actuator (exposure, health probes), Micrometer-метрики, Observation API, OpenTelemetry/OTLP/Prometheus, структурные логи, корреляция, безопасные thread/heap dump | Настройка аутентификации на эндпоинтах (→ `spring-security`); JDK-диагностика рантайма |
| `java-hibernate-jpa` | Сущности и маппинг, JPQL/HQL, N+1, lazy loading, id-генерация, `equals`/`hashCode`, каскады, пагинация, batching, блокировки, кэш, Lombok на entity | Spring Data-специфика (репозитории, транзакции) — вместе с `java-springboot`; интеграционные тесты — `java-testcontainers` |
| `spring-boot-4-migration` | **Только** явная миграция 3.x → 4.0 или починка сборки/тестов, сломанных этой миграцией | Проект уже на 4.2.0: для 4.0→4.1/4.1→4.2 брать официальные release notes/upgrade guide, а не этот навык |

Правила работы с навыками:

- Внутри навыка сначала читать `SKILL.md` (это роутер), затем — **только те** файлы из
  `references/`, которые нужны текущему шагу. Не читать все references подряд.
- Примеры в навыках написаны под Boot 4.1.1 / 3.5.16. Для 4.2.0 проверять отличия по официальной
  документации (Context7 или webfetch), при конфликте приоритет у официальной документации.
- `spring-boot-4-migration` содержит ссылки на внешние гайды — их можно использовать как источник
  актуальных требований, но сам workflow миграции к этому проекту не применять.

### 4.2 Глобальные навыки (доступны из `~/.config/opencode/skills/`)

Использовать, когда задача выходит за рамки project-level навыков:

| Навык | Условие применения |
| --- | --- |
| `jpa-query-reviewer` | Ревью запросов/маппинга на предмет числа запросов, N+1, пагинации, транзакций, блокировок |
| `spring-boot-failure-analyzer` | Падение старта приложения / `ApplicationContext` (BeanCreationException, бины, конфиг, профили, порты) |
| `maven-dependency-upgrader` | Планирование и валидация апгрейда зависимостей/плагинов/BOM — **только по явному запросу** пользователя |
| `321-frameworks-spring-boot-testing-unit-tests` | Чистые unit-тесты (`@ExtendWith(MockitoExtension.class)`) и слайсы контроллеров |
| `322-frameworks-spring-boot-testing-integration-tests` | Интеграционные тесты: Testcontainers + `@ServiceConnection`, `@DataJdbcTest`, HTTP-тесты |
| `spring-ai-tool-reviewer` | Только если в проекте появятся Spring AI `@Tool`/`ToolCallback` |
| `db-postgres-data-definition` | Проектирование DDL/именование таблиц PostgreSQL |
| `java-generate-entity` | Генерация JPA-сущностей по таблицам |
| `commit-msg` | Подготовка commit message в формате `<type>/<ticket>: <description>` |
| `context7-mcp` | Работа с актуальной документацией библиотек (см. §5) |

Остальные глобальные навыки (`caveman`, `pohuy`, `telemost-calls`, `profkom-vsgutu-copywriter`)
к задачам этого репозитория отношения не имеют — не загружать.

Для коммитов использовать `commit-msg` (формат `<type>/<ticket>: <description>`) и коммитить только
по явному запросу пользователя.

## 5. MCP-серверы

MCP настроены глобально в `~/.config/opencode/opencode.json`; в репозитории своей MCP-конфигурации
нет. Подключать новые серверы самостоятельно запрещено — только по просьбе пользователя.

| Сервер | Статус | Когда и как использовать |
| --- | --- | --- |
| `serena` | включён | Вызывать через `tools.serena.*` в Code Mode. В начале сессии — `initial_instructions`; затем memories и навигация по коду. Пока в `.serena/project.yml` `language_servers: []`, символьные инструменты недоступны — использовать файловые `read`/`grep`/`glob`/`search_for_pattern`. |
| `context7` | **выключен** | Включать/настраивать автоматически нельзя. Если пользователь включил и нужна актуальная документация библиотеки/фреймворка — следовать глобальному `~/.config/opencode/AGENTS.md`: `resolve-library-id` → `query-docs` (один концепт на запрос). Если выключен — брать официальную документацию через `webfetch`. |
| `meeting_recorder` | включён | Только задачи про созвоны/записи/транскрипты. К разработке этого проекта не применять и не вызывать. |

Условия по Serena (важно):

- Первый вызов в сессии — `initial_instructions` (требование MCP-сервера); он же активирует проект.
  Не вызывать несуществующие инструменты и не угадывать их имена.
- В `.serena/project.yml` сейчас `language_servers: []` — символьные инструменты (`find_symbol`,
  `find_referencing_symbols`, `get_symbols_overview`) работать не будут. Перед символьной работой
  добавить `java` в `language_servers`, выполнить `serena download-ls-dependencies` и перезапустить
  сессию; до этого использовать файловые инструменты (`grep`, `glob`, `read`, `search_for_pattern`).
  Тривиальное чтение файла дешевле делать обычным `read`, а не через Serena.
- Memories: `mem:core` — точка входа, далее по ссылкам `mem:*` (`tech_stack`, `conventions`,
  `suggested_commands`, `task_completion`, `memory_maintenance`). Читать по мере необходимости, не
  все сразу. Для записи использовать Serena `write_memory`, не редактировать файлы вручную без
  необходимости.
- Записывать в memories только устойчивые неочевидные конвенции; не дублировать этот файл и README.
  Не использовать последовательность `mem:` в обычном тексте (например, в JDBC URL) — Serena
  примет её за ссылку на память.
- Перед удалением/переименованием файлов и после крупных изменений — `serena memories check`.

## 6. Экономия токенов (обязательное правило)

Агенты обязаны минимизировать расход контекста. Это не рекомендация, а требование к работе:

1. **Сначала дешёвая разведка:** `glob`/`grep`/`git status --short`, списки файлов — вместо чтения
   файлов целиком. Читать файл — только когда он реально нужен для правки.
2. **Читать диапазонами:** `read` с `offset`/`limit` для больших файлов; не выводить большие логи,
   а извлекать строки ошибок (`grep -n`, `tail`).
3. **Навыки — по одному и только нужные references.** `SKILL.md` является роутером; не читать все
   `references/` «на всякий случай».
4. **Не повторять одинаковые команды и чтения.** Результат, уже полученный в сессии, повторно не
   запрашивать.
5. **Не дампить в контекст:** `.git/`, `.idea/`, `target/`, `node_modules/`, бинарники, полные
   dependency tree — только отфильтрованные фрагменты.
6. **Правки — точечные:** `edit` вместо перезаписи файла; не переписывать файл целиком ради
   маленького изменения.
7. **Общение — кратко:** без пересказа очевидного, без длинных преамбул и повторов задания; итог —
   что изменено, где, чем проверено.
8. **Закрытые темы сжимать** (`compress`), если обсуждение завершено и детали больше не нужны.
9. **Широкий поиск — делегировать субагенту** (`explore`), когда нужно просмотреть много файлов, а
   не держать их содержимое в основном контексте.
10. Не копировать в ответ содержимое файлов и навыков; ссылаться на пути и кратко резюмировать.

## 7. Рабочий процесс

1. Прочитать `AGENTS.md` (этот файл) и при необходимости `mem:core`.
2. Определить фактическое состояние по `pom.xml` и `src` (стек §2).
3. Выбрать ровно один профильный навык (§4) и загрузить его через `skill`.
4. Реализовать изменение точечно, соблюдая стиль окружающего кода.
5. Проверка: `JAVA_HOME=/opt/idea/jbr ./mvnw verify`; для изменений только в документации и
   конфигурации — `git status --short` (только ожидаемые пути).
6. При изменении API/стека обновить README.md и этот файл; устойчивые конвенции — в Serena memories.
7. Коммит — только по явному запросу, сообщение в формате `<type>/<ticket>: <description>`.

## 8. Полезные команды

```bash
git status --short
git log --oneline
JAVA_HOME=/opt/idea/jbr ./mvnw verify           # сборка и тесты
JAVA_HOME=/opt/idea/jbr ./mvnw spring-boot:run  # запуск на :8080
curl -fsS localhost:8080/actuator/health
curl -fsS localhost:8080/api/tasks
curl -fsS -X POST localhost:8080/api/tasks \
  -H 'Content-Type: application/json' \
  -d '{"title":"Demo","description":"...","done":false}'
serena memories check
serena project health-check
```

H2 console: <http://localhost:8080/h2-console> (`jdbc:h2:mem`, база `cruddb`, user `sa`, пароль пустой).

## 9. Источники

- README репозитория — описание проекта, стек, API и каталог project-level навыков.
- `.opencode/skills/SOURCES.txt` — происхождение навыков (github/awesome-copilot, MIT).
- `.serena/memories/` — краткие заметки агентов о конвенциях и командах.
- Официальная документация Spring Boot 4.2 / Spring Framework 7 / Spring Security 7 /
  Hibernate 7 / Testcontainers 2 — приоритетнее навыков при конфликте.
