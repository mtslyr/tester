package manzherok.at.core.kafka;

import org.apache.kafka.common.serialization.StringSerializer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;

import java.util.Properties;

public class KafkaProducerConfig {
    public static Producer<String, String> createProducer(String bootstrapServer) {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);

        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        props.put("metadata.max.age.ms", "30000");
        props.put("reconnect.backoff.ms", "1000");
        props.put("reconnect.backoff.max.ms", "10000");
        props.put("retry.backoff.ms", "1000");
        props.put("request.timeout.ms", "60000");
        props.put("delivery.timeout.ms", "120000");
        props.put("linger.ms", "0");
        props.put("batch.size", "16384");
        props.put("connections.max.idle.ms", "0");
        props.put("metadata.max.idle.ms", "300000");
        props.put("client.dns.lookup", "use_all_dns_ips");
        props.put("socket.connection.setup.timeout.ms", "5000");
        props.put("socket.connection.close.timeout.ms", "5000");

        return new KafkaProducer<>(props);
    }
}