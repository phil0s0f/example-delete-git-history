# example-delete-git-history

## AI skills for Spring Boot / Java

Project-level OpenCode skills live in `.opencode/skills/`. They are loaded on demand by
the agent when the task matches their description.

| Skill | Purpose |
| --- | --- |
| `java-springboot` | Application code: controllers, validation, ProblemDetail, Spring Data JPA/JDBC, RestClient, config, Kafka/AMQP, caching, scheduling, virtual threads, AOT |
| `create-spring-boot-java-project` | Scaffold a new Boot project from start.spring.io (Maven/Gradle, PostgreSQL, security, Docker) |
| `spring-boot-testing` | Test strategy: slices, Testcontainers `@ServiceConnection`, Failsafe, `@MockitoBean`, JUnit, AssertJ |
| `java-testcontainers` | Framework-neutral Testcontainers 2.x patterns |
| `spring-security` | Spring Security 6/7: filter chain lambda DSL, method security, OAuth2 JWT, OIDC, CSRF/CORS |
| `spring-observability` | Actuator, Micrometer, Observation API, OTLP/Prometheus, structured logging |
| `java-hibernate-jpa` | Hibernate 6/7 / JPA pitfalls: N+1, lazy loading, ids, equals/hashCode, cascades, locking |
| `spring-boot-4-migration` | Explicit Spring Boot 3.x → 4.0 migration workflow |

Source: [github/awesome-copilot](https://github.com/github/awesome-copilot) (`skills/*`),
MIT-licensed. See `.opencode/skills/SOURCES.txt` and
`.opencode/skills/LICENSE-awesome-copilot.txt`.

Usage example:

```text
@java-springboot Review my controller and error handling
@spring-boot-testing How should I test this repository?
```

To update, re-copy the skill folders from the upstream repository.
