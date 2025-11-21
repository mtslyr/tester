package manzherok.at.core.extensions;

import manzherok.at.core.annotations.Database;
import manzherok.at.util.Util;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.lang.reflect.Method;

public class DatabaseExtension implements BeforeEachCallback, AfterEachCallback {
    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        Method method = context.getRequiredTestMethod();
        Database dbAnnotation = method.getAnnotation(Database.class);

        if (dbAnnotation == null) return;

        Util.databaseService.setupLocal();

    }
    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        Util.databaseService.teardown();
    }
}