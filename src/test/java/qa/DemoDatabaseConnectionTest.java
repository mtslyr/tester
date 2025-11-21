package qa;

import manzherok.at.core.annotations.Database;
import manzherok.at.core.annotations.SSH;
import manzherok.at.core.extensions.DatabaseExtension;
import manzherok.at.core.extensions.SSHExtension;
import manzherok.at.core.ssh.SSHTarget;
import manzherok.at.test.BaseTest;
import manzherok.at.core.exception.TestException;
import manzherok.at.util.Util;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({DatabaseExtension.class, SSHExtension.class})
public class DemoDatabaseConnectionTest extends BaseTest {

    @Test
//    @SSH(targets = {SSHTarget.DATABASE})
    @Database
    public void dbConnectionTest() {
        // FIXME: override
        step(
                "Make SQL",
                () -> {
                    try {
                        Util.executeSqlQueryAndStash("select * from backend.rescuers");
                    } catch (Exception e) {
                        throw new TestException(e);
                    }
                }
        );
    }
}
