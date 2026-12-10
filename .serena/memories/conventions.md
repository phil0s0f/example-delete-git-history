# Conventions
- Пакет по фиче: `com.example.crud.task` содержит entity, repository, service, DTO, controller и обработчик ошибок.
- `Task`: surrogate `Long id` (`GenerationType.IDENTITY`), `title` (100, not null), `description` (500), `done` boolean; protected no-arg конструктор для JPA; Lombok не используется.
- DTO — records: `TaskRequest` (Bean Validation) и `TaskResponse` со статическим `from(Task)`.
- Сервис: `@Transactional(readOnly = true)` на классе, write-методы помечены `@Transactional`.
- Контроллер возвращает DTO; POST — `ResponseEntity.created(URI...)`, DELETE — `@ResponseStatus(NO_CONTENT)`.
- Ошибки: `@RestControllerAdvice` возвращает `ProblemDetail`; 404 для отсутствующей задачи, 400 для валидации с картой `errors`.
- Конфиг: `spring.jpa.open-in-view=false`; Actuator публикует только `health,info`.
- Тесты: интеграционные через MockMvc, JSON — текстовыми блоками без ObjectMapper.
- При изменении стека/API обновлять README.md и AGENTS.md. Память Serena — плотные заметки со ссылками `mem:`; не дублировать README/AGENTS.