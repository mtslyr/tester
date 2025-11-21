package manzherok.at.core;

import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import manzherok.at.config.Properties;
import manzherok.at.core.kafka.KafkaClient;
import manzherok.at.core.ssh.ConnectorService;
import manzherok.at.core.ssh.SSHSession;
import manzherok.at.core.ssh.SupportsSSHConnection;
import manzherok.at.util.Util;
import org.aeonbits.owner.ConfigFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KafkaService implements ConnectorService, SupportsSSHConnection {

    private static Properties config = ConfigFactory.create(Properties.class);
    private static final Logger log = LoggerFactory.getLogger(KafkaService.class);

    private SSHSession sshSession;

    private int localPort; // выделяется под ssh-соединение

    public KafkaService(SSHSession sshSession) {
        this.sshSession = sshSession;
    }

    public KafkaService() {
    }

    @Override
    public void setup() throws Exception {
        // TODO здесь будет подключение к 10.200.19.10 через джамп
        Session session = sshSession.getSession();

        if (!session.isConnected()) {
            throw new IllegalStateException("SSH-сессия не подключена!");
        }

        log.info("[KAFKA] Использую соединение {}:{}", session.getHost(), session.getPort());

//        KafkaClient client = new KafkaClient(
//                "localhost",
//                config.kafkaLocalPort()
//        );

        // do something with the client...

    }

//    public void setupLocal() {
//        KafkaClient client = new KafkaClient(
//                config.sshHost(),
//                config.kafkaPort()
//        );
//
//        Util.setKafkaClient(client);
//    }

    @Override
    public void teardown() {
        if (this.sshSession != null) {
            closeSshPortForwarding();
        }
    }

    private void closeSshPortForwarding() {
        try {
            log.info("[KAFkA SERVICE] Закрываем SSH port forwarding...");
            this.sshSession.getSession().delPortForwardingL(localPort);
            log.info("[KAFkA SERVICE] SSH port forwarding закрыт.");
        } catch (JSchException e) {
            log.warn("[KAFKA SERVICE] Ошибка при закрытии порта.");
        }
    }

    @Override
    public boolean isReady() {
        // TODO пока возращаем состояние соединения
        return this.sshSession.getSession().isConnected();
    }
}