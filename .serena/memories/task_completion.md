# Task completion
- `JAVA_HOME=/opt/idea/jbr ./mvnw verify` — сборка и все тесты должны быть зелёными (сейчас 4).
- При изменении REST API — smoke-проверка: health, create/list/update/delete, 400 и 404.
- Изменения только в документации/конфигурации: `git status --short` содержит только ожидаемые пути.
- При изменении стека/API обновить README.md и AGENTS.md; устойчивые конвенции — в `mem:*`.