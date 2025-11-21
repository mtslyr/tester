package manzherok.at.core.kafka;

import manzherok.at.config.Properties;
import org.aeonbits.owner.ConfigFactory;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KafkaClient {
    private static final Logger log = LoggerFactory.getLogger(KafkaClient.class);
    private static Properties config = ConfigFactory.create(Properties.class);
    private String host;

    private int port;

    public KafkaClient(@NotNull String host, @NotNull int port) {
        this.host = host;
        this.port = port;
    }

    //FIXME
//    public KafkaProducer createProducer(KafkaTopic topic) {
//        log.info("[KAFKA] Создаю Kafka Producer {}:{} для топика {}", host, port, KafkaTopic.getTopic(topic));
//        KafkaProducer producer = new KafkaProducer(
//                KafkaTopic.getTopic(topic),
//                KafkaProducerConfig.createProducer("%s:%s".formatted(host, port))
//        );
//
//        return producer;
//    }

    // FIXME
//    public enum KafkaTopic {
//        YOUR_TOPIC;
//
//        public static String getTopic(KafkaTopic topic) {
//            String t = "";
//            switch (topic) {
//                case YOUR_TOPIC -> t = config.yourKafkaTopic();
//                default -> throw new IllegalArgumentException("Нет топика");
//            }
//
//            return t;
//        }
//    }
}