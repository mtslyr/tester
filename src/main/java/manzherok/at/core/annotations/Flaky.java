package manzherok.at.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для пометки тестов, которые нестабильны или ожидаются быть нестабильными.
 * Является обёрткой для {@link io.qameta.allure.Flaky}.
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@io.qameta.allure.Flaky
public @interface Flaky {
    String reason();
    Level flakiness();

    enum Level {
        /**
         * Тест ожидается быть нестабильным в будущем.
         */
        MAYBE,

        /**
         * Тест уже является нестабильным.
         */
        EXPECTED
    }
}