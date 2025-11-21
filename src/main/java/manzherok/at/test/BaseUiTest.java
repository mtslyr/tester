package manzherok.at.test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;


public class BaseUiTest extends BaseTest {
    @BeforeAll
    public static void before() {
        Configuration.browser = CustomWebDriverProvider.class.getName();
        Configuration.clickViaJs = true;
//        Configuration.timeout = config.browserTimeout();
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "normal";
    }

    @AfterEach
    public void afterEach() {
        Selenide.closeWebDriver();
    }

}
