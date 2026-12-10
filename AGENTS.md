# AGENTS.md

Инструкции для AI-агентов, работающих в этом репозитории. Читать целиком перед первой задачей.

## 1. Что это за проект

`example-delete-git-history` — учебный/демонстрационный репозиторий (изначально создан для
отработки удаления истории git), который развивается как **Spring Boot приложение**.

Текущее состояние: работает демонстрационное CRUD-приложение для сущности `Task`
(`src/main/java/com/example/crud`): REST API `/api/tasks`, Spring Data JPA, встроенная H2,
валидация, `ProblemDetail`, Actuator и интеграционные тесты на MockMvc. В репозитории также лежат
конфигурация Serena, набор project-level навыков OpenCode и README.

Архитектура — обычное серверное Spring Boot приложение. При расхождении фактического кода с этим
файлом — **источник истины это код и `pom.xml`**, а этот файл нужно обновить.

## 2. Зафиксированный технологический стек (не менять без явного указания пользователя)

| Параметр | Значение |
| --- | --- |
| Spring Boot | **4.2.0** (Spring Framework 7, Jackson 3, Jakarta EE 11, Hibernate 7) |
| Java | **25** (LTS), `maven.compiler.release=25`, toolchain 25 |
| Сборка | **Maven** (`pom.xml`, Maven Wrapper `./mvnw`) |
| БД | H2 in-memory (демо); PostgreSQL — при переходе на внешнюю БД |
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
- Скаффолдинг нового проекта — через start.spring.io с явными параметрами:
  `type=maven-project`, `bootVersion=4.2.0`, `javaVersion=25`.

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

Навыки загружаются по требованию, когда задача совпадает с их описанием. **Одновременно держать
активным минимум навыков**: сначала определить стек и тип задачи, затем загрузить ровно один
профильный навык (второй — только если задача действительно на стыке тем).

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

## 5. MCP-серверы

MCP настроены глобально в `~/.config/opencode/opencode.json`; в репозитории своей MCP-конфигурации
нет. Подключать новые серверы самостоятельно запрещено — только по просьбе пользователя.

| Сервер | Статус | Когда и как использовать |
| --- | --- | --- |
| `serena` | включён | Навигация и правки по символам: поиск определений/ссылок, обзор файла, точечные замены; чтение/запись `memories`; `activate_project` при старте. Не использовать для тривиального чтения файла (быстрее `read`/`grep`). |
| `context7` | **выключен** | Включать/настраивать автоматически нельзя. Если пользователь включил и нужна актуальная документация библиотеки/фреймворка — следовать глобальному `~/.config/opencode/AGENTS.md`: `resolve-library-id` → `query-docs` (один концепт на запрос). Если выключен — брать официальную документацию через `webfetch`. |
| `meeting_recorder` | включён | Только задачи про созвоны/записи/транскрипты. К разработке этого проекта не применять. |

Условия по Serena (важно):

- В `.serena/project.yml` сейчас `language_servers: []` — символьные инструменты (`find_symbol`,
  `find_referencing_symbols`, `get_symbols_overview`) работать не будут. Перед символьной работой
  добавить `java` в `language_servers`, выполнить `serena download-ls-dependencies` и перезапустить
  сессию; до этого использовать файловые инструменты (`grep`, `glob`, `read`, `search_for_pattern`).
- Memories: `mem:core` — точка входа, далее по ссылкам `mem:*` (`tech_stack`, `conventions`,
  `suggested_commands`, `task_completion`, `memory_maintenance`). Читать по мере необходимости, не
  все сразу.
- Записывать в memories только устойчивые неочевидные конвенции; не дублировать этот файл и README.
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
2. Определить стек по `pom.xml`/`src` (если кода ещё нет — использовать значения из §2).
3. Выбрать ровно один профильный навык (§4) и загрузить его.
4. Реализовать изменение точечно, соблюдая стиль окружающего кода.
5. Проверка: `JAVA_HOME=<jdk-25> ./mvnw verify`; для изменений только в документации и
   конфигурации — `git status --short` (только ожидаемые пути).
6. Обновить README-каталог навыков при изменении набора навыков; обновить этот файл при изменении
   стека или правил.

## 8. Полезные команды

```bash
git status --short
git log --oneline
JAVA_HOME=<jdk-25> ./mvnw verify        # сборка и тесты
JAVA_HOME=<jdk-25> ./mvnw spring-boot:run
curl -fsS localhost:8080/actuator/health
serena memories check
serena project health-check
```

## 9. Источники

- README репозитория — каталог project-level навыков.
- `.opencode/skills/SOURCES.txt` — происхождение навыков (github/awesome-copilot, MIT).
- `.serena/memories/` — краткие заметки агентов о конвенциях и командах.
- Официальная документация Spring Boot 4.2 / Spring Framework 7 / Spring Security 7 /
  Hibernate 7 / Testcontainers 2 — приоритетнее навыков при конфликте.
