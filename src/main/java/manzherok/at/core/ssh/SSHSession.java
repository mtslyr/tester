package manzherok.at.core.ssh;

import com.jcraft.jsch.Session;

public abstract class SSHSession {
    protected final Session session;

    protected SSHSession(Session session) {
        this.session = session;
    }

    public Session getSession() { return session; }

    public void close() {
        if (session != null && session.isConnected()) {
            session.disconnect();
        }
    }
}
