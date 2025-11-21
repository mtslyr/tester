package manzherok.at.test;
import com.codeborne.selenide.logevents.SelenideLogger;
import manzherok.at.config.Properties;
import manzherok.at.core.DatabaseService;
import manzherok.at.core.KafkaService;
import manzherok.at.core.exception.TestException;
import manzherok.at.core.http.RequestSpecificationBuilder;
import manzherok.at.core.http.SpecificationBuilder;
import manzherok.at.util.Stash;
import manzherok.at.core.kafka.KafkaClient;
import manzherok.at.util.Util;
import org.aeonbits.owner.ConfigFactory;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;

// TODO: Лучше понять процесс, по которому пишем тесты
public class BaseTest {

    protected static Properties config = ConfigFactory.create(Properties.class);
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected static SpecificationBuilder specificationBuilder = new RequestSpecificationBuilder();

    protected TestInfo testInfo;

    @io.qameta.allure.Step("{stepDescription}")
    protected static void step(String stepDescription, @NotNull manzherok.at.core.Step step) {
        log.info("Шаг: " + stepDescription);
        try {
            step.exec();
        } catch (SQLException | InterruptedException | TestException e) {
            log.error("{}", e.getStackTrace());
            throw new RuntimeException(e.getMessage());
        }
    }

    @BeforeAll
    public static void init() throws Exception {
        SelenideLogger.addListener("AllureSelenide",
            new CustomAllureSelenide().screenshots(true).savePageSource(true));

        // init services
        Util.databaseService = new DatabaseService();
        Util.kafkaService = new KafkaService();
    }

    @BeforeEach
    public void beforeEach(TestInfo testInfo) {
        this.testInfo = testInfo;
    }

    @AfterEach
    public void afterEach() {
        Stash.getInstance().clear();
        BaseTest.specificationBuilder = new RequestSpecificationBuilder();
    }

    protected static void logAndRethrowAsTestException(Exception e) throws TestException {
        log.error("{}", e.getMessage());
        throw new TestException(e);
    }

    protected void logRollbackStart() {
        String testMethodName = testInfo.getTestMethod().get().getName();
        log.info("[TEST][{}] возвращаю ДБ в исходное состояние...", testMethodName);
    }

    protected void logRollbackEnd() {
        String testMethodName = testInfo.getTestMethod().get().getName();
        log.info("[TEST][{}] вернул ДБ в исходное состояние.", testMethodName);
    }

}
