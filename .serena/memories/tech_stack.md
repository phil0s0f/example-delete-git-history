# Tech stack
- IntelliJ IDEA Java module only (`.idea/example-delete-git-history.iml`, type `JAVA_MODULE`); module root is the project root.
- `.idea/misc.xml`: project SDK name `openjdk-26`, language level `JDK_26`. PATH `java` is OpenJDK 21; JDK 26 not installed.
- No Maven/Gradle, no dependency management, no frameworks.
- IntelliJ Palantir Java Format plugin configured but disabled (`.idea/palantir-java-format.xml`).
- No build system yet; installed OpenCode skills target Spring Boot 3/4, Spring Security 6/7, Hibernate/JPA, Testcontainers — the intended stack.
- Serena 2.1.0 CLI, LSP backend, no language servers installed (`~/.serena/language_servers` empty).