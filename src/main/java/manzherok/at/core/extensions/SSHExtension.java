package manzherok.at.core.extensions;

import manzherok.at.core.DatabaseService;
import manzherok.at.core.KafkaService;
import manzherok.at.core.annotations.SSH;
import manzherok.at.core.ssh.*;
import manzherok.at.util.Util;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class SSHExtension implements BeforeEachCallback, AfterEachCallback {
    private static final Logger log = LoggerFactory.getLogger(SSHExtension.class);
    private SSHSession sshSession;
    private Map<SSHTarget, ConnectorService> services = new HashMap<>();

    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        Method method = context.getRequiredTestMethod();
        SSH sshAnnotation = method.getAnnotation(SSH.class);

        if (sshAnnotation == null) return;

        for (SSHTarget target : sshAnnotation.targets()) {
            SSHSession sshSession = SSHSessionFactory.create(target);
            ConnectorService service = createService(target, sshSession);
            service.setup();
            services.put(target, service);
        }
    }

    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        services.values().forEach(ConnectorService::teardown);
        services.clear();

        if (sshSession != null) {
            sshSession.close();
        }
    }

    private ConnectorService createService(SSHTarget target, SSHSession session) {
        ConnectorService service;
        switch (target) {
            case DATABASE:
                log.info("[EXTENSION] Cоздаю DatabaseService");
                service = new DatabaseService(session);
                Util.databaseService = (DatabaseService) service;
                return service;
            case KAFKA:
                log.info("[EXTENSION] Cоздаю KafkaService");
                service = new KafkaService(session);
                Util.kafkaService = (KafkaService) service;
                return service;
            default:
                throw new IllegalArgumentException("Неисвестный таргет " + target);
        }
    }
}
