# Commands
Требуется JDK 25:
- `JAVA_HOME=/opt/idea/jbr ./mvnw verify` — компиляция и тесты (сейчас 4).
- `JAVA_HOME=/opt/idea/jbr ./mvnw spring-boot:run` — запуск на :8080.
- `/usr/lib/jvm/java-25-openjdk-amd64/bin/java -jar target/crud-demo-0.0.1-SNAPSHOT.jar` — запуск собранного jar.

Smoke:
- `curl -fsS localhost:8080/actuator/health`
- `curl -fsS localhost:8080/api/tasks`
- `curl -fsS -X POST localhost:8080/api/tasks -H 'Content-Type: application/json' -d '{"title":"Demo","description":"...","done":false}'`
- H2 console: http://localhost:8080/h2-console (`jdbc:h2:mem`, база `cruddb`, `sa`, пустой пароль).

Git и Serena:
- `git status --short`, `git log --oneline`
- `serena memories check`
- `serena project health-check` — требует настроенного Java language server.