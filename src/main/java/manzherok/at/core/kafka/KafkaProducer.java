package manzherok.at.core.kafka;

import lombok.NoArgsConstructor;
import lombok.Setter;
import manzherok.at.core.http.Body;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@NoArgsConstructor
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);

    @Setter
    private String topic;

    @Setter
    private Producer<String, String> producer;

    public KafkaProducer(String topic, Producer<String, String> producer) {
        this.topic = topic;
        this.producer = producer;
    }

    public void send(String key, Body body) {
        try {
            ProducerRecord<String, String> record = new ProducerRecord<>(
                    this.topic,
                    key,
                    body.toString()
            );


            producer.send(record, (metadata, exception) -> {
                if (exception == null) {
                    log.info("[KAFKA] Сообщение отправлено: {}/{}, offset={}",
                            this.topic,
                            metadata.partition(),
                            metadata.offset()
                    );
                    log.info("[KAFKA] Сообщение: {}", body.get("id"));

                } else {
                    log.error("[KAFKA] Ошибка при отправке сообщения в топик {}", this.topic);
                    exception.printStackTrace();
                }
            });
        } catch (Exception e) {
            log.error("[KAFKA] Ошибка при отправке сообщения в топик {}", this.topic);
            e.printStackTrace();
        } finally {
            producer.flush();
            producer.close();
        }

    }
}
