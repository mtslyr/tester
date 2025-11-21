package qa;
import manzherok.at.core.annotations.Kafka;
import manzherok.at.core.annotations.SSH;
import manzherok.at.core.extensions.KafkaExtension;
import manzherok.at.core.extensions.SSHExtension;
import manzherok.at.core.http.Body;
import manzherok.at.core.kafka.KafkaClient;
import manzherok.at.core.ssh.SSHTarget;
import manzherok.at.util.Util;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import manzherok.at.test.BaseTest;
import org.junit.jupiter.api.extension.ExtendWith;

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
//        step(
//                "Push message",
//                () -> {
//                    var producer = Util.getKafkaClient().createProducer(KafkaClient.KafkaTopic.TRACKER_COORDINATES);
//                    producer.send(
//                            "AT DEMO",
//                            new Body().add("content", "hello")
//                    );
//                }
//        );
    }
}