# example-delete-git-history

Демонстрационное Spring Boot CRUD-приложение для сущности `Task` (REST + H2); изначально репозиторий создавался для отработки удаления истории git.
Ветка `main`, remote origin: https://github.com/phil0s0f/example-delete-git-history.git.

## Source map
- `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/` — Maven Wrapper, Spring Boot 4.2.0, Java 25.
- `src/main/java/com/example/crud/` — `CrudDemoApplication`; пакет `task`: `Task`, `TaskRepository`, `TaskService`, `TaskRequest`, `TaskResponse`, `TaskController`, `TaskNotFoundException`, `ApiExceptionHandler`.
- `src/main/resources/application.properties` — H2 in-memory, JPA, H2 console, Actuator.
- `src/test/java/` — `TaskControllerIntegrationTest` (MockMvc, CRUD/validation/404) и `CrudDemoApplicationTests` (context load).
- `README.md` — стек, API, запуск, навыки; `AGENTS.md` — правила для агентов.
- `.serena/memories/` — эти заметки; `.opencode/skills/` — 8 project-level навыков (untracked).

## References
- Стек и ограничения окружения: `mem:tech_stack`.
- Соглашения по коду и API: `mem:conventions`.
- Команды сборки, запуска и smoke-проверки: `mem:suggested_commands`.
- Критерии завершения задачи: `mem:task_completion`.
- Правила ведения памяти: `mem:memory_maintenance`.