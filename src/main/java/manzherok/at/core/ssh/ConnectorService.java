package manzherok.at.core.ssh;

public interface ConnectorService {
    void setup() throws Exception;
    void teardown();
    boolean isReady();
}
