package manzherok.at.core;

import manzherok.at.config.Properties;
import manzherok.at.core.ssh.ConnectorService;
import manzherok.at.core.ssh.SSHSession;
import manzherok.at.core.ssh.SupportsSSHConnection;
import org.aeonbits.owner.ConfigFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService implements ConnectorService, SupportsSSHConnection {
    private static Properties config = ConfigFactory.create(Properties.class);
    private static final Logger log = LoggerFactory.getLogger(DatabaseService.class);

    private SSHSession sshSession;
    private Connection connection;
    private int localPort; // выделяется под ssh-соединение

    private static final String DB_HOST = "";

    private static final int DB_PORT = 0;
    private static final int DB_LOCAL_PORT = 0;
    private static final String DB_NAME = "config.databaseName()";
    private static final String DB_USER = "config.databaseUser()";
    private static final String DB_PASSWORD = "config.databaseUser()";

    public DatabaseService(SSHSession sshSession) {
        this.sshSession = sshSession;
    }

    // Для запуска в локальной среде ssh нам не нужен, создаем сервис без ssh-сессии
    public DatabaseService() {
    }

    @Override
    public void setup() throws Exception {
        localPort = sshSession.getSession().setPortForwardingL(
                0, DB_HOST, DB_PORT);

        String jdbcUrl = "jdbc:postgresql://localhost:" + localPort + "/" + DB_NAME;
        log.info("[DB SERVICE] Создаю JDBC-подключение: {}", jdbcUrl);
        connection = DriverManager.getConnection(jdbcUrl, DB_USER, DB_PASSWORD);
    }

    public void setupLocal() throws Exception {
        String jdbcUrl = "jdbc:postgresql://127.0.0.1:" + DB_LOCAL_PORT + "/" + DB_NAME;
        log.info("[DB SERVICE] Создаю JDBC-подключение: {}", jdbcUrl);
        connection = DriverManager.getConnection(jdbcUrl, DB_USER, DB_PASSWORD);
    }

    @Override
    public void teardown() {
        closeDatabaseConnection();

        if (this.sshSession != null) {
            closeSshPortForwarding();
        }
    }

    @Override
    public boolean isReady() {
        boolean closed = true;
        try {
            closed = connection.isClosed();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return connection != null && !closed;
    }

    private void closeDatabaseConnection() {
        try {
            log.info("[DB SERVICE] Закрываем соединение...");
            if (this.connection != null) this.connection.close();
            log.info("[DB SERVICE] Соединение закрыто.");
        } catch (SQLException e) {
            log.warn("[DB SERVICE] Ошибка при закрытии соединения.");
        }
    }

    private void closeSshPortForwarding() {
        try {
            log.info("[DB SERVICE] Закрываем SSH port forwarding...");
            sshSession.getSession().delPortForwardingL(localPort);
            log.info("[DB SERVICE] SSH port forwarding закрыт");
        } catch (Exception ignored) {
            log.warn("[DB SERVICE] Ошибка при закрытии порта.");
        }
    }

    public Connection getConnection() { return this.connection; }
}