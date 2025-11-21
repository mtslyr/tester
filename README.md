# Quick start

## Just step...

```java
@Tag(Tags.API)
public class ApiDemoTest extends BaseTest {

    @Test
    public void apiDemo() {
        step(
                "Make GET",
                () -> {
                    DemoApi.getInventory(
                            specificationBuilder.empty().build()
                    );
                }
        );

        step(
                "Validation",
                () -> {
                    Stash.getInstance().getResponse()
                            .then()
                            .statusCode(HttpStatus.SC_OK);
                }
        );
    }
}
```

```java
@ExtendWith({DatabaseExtension.class, SSHExtension.class})
public class DemoDatabaseConnectionTest extends BaseTest {

    @Test
//    @SSH(targets = {SSHTarget.DATABASE}) // ssh connection tool
    @Database // local connection
    public void dbConnectionTest() {
        // FIXME: override
        step(
                "Make SQL",
                () -> {
                    try {
                        Util.executeSqlQueryAndStash("select * from backend.rescuers");
                    } catch (Exception e) {
                        throw new TestException(e);
                    }
                }
        );
    }
}
```

```java
@ExtendWith(SSHExtension.class)
@ExtendWith(KafkaExtension.class)
public class KafkaDemoTest extends BaseTest {
    @Test
//    @SSH(targets = {SSHTarget.KAFKA})
    @Kafka
    @Tag("KafkaDemo")
    @DisplayName("Кафка демонстрационный тест")
    public void kafkaDemo() {
        //FIXME: override on your kafka
        step(
                "Push message",
                () -> {
                    var producer = Util.getKafkaClient().createProducer(KafkaClient.KafkaTopic.TRACKER_COORDINATES);
                    producer.send(
                            "AT DEMO",
                            new Body().add("content", "hello")
                    );
                }
        );
    }
}
```

## Run it!

```bash
mvn test -Dgroups=API -DlogsToFile=false
```
