# Tech stack
- Spring Boot 4.2.0 (Spring Framework 7, Jackson 3 `tools.jackson.*`, Jakarta EE 11, Hibernate 7), Java 25 (`<java.version>25</java.version>`).
- Maven через wrapper 3.3.4 (Maven 3.10.2); Gradle не используется.
- Зависимости: `spring-boot-starter-webmvc`, `-data-jpa`, `-validation`, `-actuator`, `spring-boot-h2console`, H2 runtime, devtools; test-стартеры actuator/data-jpa/validation/webmvc.
- БД: H2 in-memory `jdbc:h2:mem` с именем `cruddb` (user `sa`, пустой пароль); схема через `spring.jpa.hibernate.ddl-auto=update`; консоль `/h2-console`.
- Тесты: JUnit Jupiter + AssertJ + MockMvc; `@SpringBootTest` + `@AutoConfigureMockMvc` из `org.springframework.boot.webmvc.test.autoconfigure`; `@Transactional` для отката.
- Окружение: `java` в PATH — 21, поэтому нужен `JAVA_HOME` JDK 25. Рабочий вариант — `/opt/idea/jbr` (25.0.4, с javac); `/usr/lib/jvm/java-25-openjdk-amd64` — только JRE (javac отсутствует).