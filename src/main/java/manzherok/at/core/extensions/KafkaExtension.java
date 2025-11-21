package manzherok.at.core.extensions;

import manzherok.at.config.Properties;
import manzherok.at.core.KafkaService;
import manzherok.at.core.annotations.Kafka;
import manzherok.at.core.kafka.KafkaClient;
import manzherok.at.util.Util;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.lang.reflect.Method;

public class KafkaExtension implements BeforeEachCallback, AfterEachCallback {
    private static final Properties config = ConfigFactory.create(Properties.class);
    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        Method method = context.getRequiredTestMethod();
        Kafka kafkaAnnotation = method.getAnnotation(Kafka.class);

        if (kafkaAnnotation == null) return;

//        Util.kafkaService.setupLocal();
    }

    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        Util.kafkaService.teardown();
    }
}