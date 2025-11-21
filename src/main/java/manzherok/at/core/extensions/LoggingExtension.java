package manzherok.at.core.extensions;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;

public class LoggingExtension implements BeforeEachCallback, AfterEachCallback {

    protected static final Logger log = LoggerFactory.getLogger(LoggingExtension.class);

    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        Method method = context.getTestMethod().orElseThrow();
        Class<?> testClass = context.getTestClass().orElseThrow();
        String testClassName = testClass.getName();
        log.info("[TEST] запуск теста {}.{} ...", testClassName, method.getName());

    }
    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        Method method = context.getTestMethod().orElseThrow();
        Class<?> testClass = context.getTestClass().orElseThrow();
        String testClassName = testClass.getName();
        log.info("[TEST] Запуск теста {}.{} завершен.", testClassName, method.getName());
    }
}