# DI Demo (Spring Boot)

Minimal project to demonstrate Dependency Injection with Spring Boot using:
- Interface (`MessageService`)
- Two implementations (`EmailMessageService`, `SmsMessageService`)
- Constructor injection into `NotificationController`
- `@Primary` to choose the default implementation

## Run
```bash
./mvnw spring-boot:run
# or if Maven is installed globally
mvn spring-boot:run
```
Open:
```
http://localhost:8080/notify?to=alice@example.com&msg=Hello
```
Expected (since Email is @Primary):
```
Email sent to alice@example.com with message: Hello
```

## Switch implementation
Remove `@Primary` from `EmailMessageService` and inject the SMS implementation explicitly with `@Qualifier` if you like.
