package manzherok.at.core.ssh;

import com.jcraft.jsch.JSchException;

public class SSHSessionFactory {
    public static SSHSession create(SSHTarget target) throws JSchException {
        switch (target) {
            case DATABASE:
//                return new DirectSSHSession();
            case KAFKA:
//                return new JumpSSHSession();
            default:
                throw new IllegalArgumentException("Неподдерживаемый SSHTarget: " + target);
        }
    }
}
