package manzherok.at.test;

import com.codeborne.selenide.WebDriverProvider;
import manzherok.at.pages.ModalCloseListener;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.events.EventFiringDecorator;
import java.util.Collections;

public class CustomWebDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(Capabilities capabilities) {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--remote-allow-origins=*",
                "--window-size=1920,1080",
                "--disable-blink-features=AutomationControlled"
        );
        chromeOptions.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        chromeOptions.setExperimentalOption("useAutomationExtension", false);
        chromeOptions.setAcceptInsecureCerts(true);

        ChromeDriver baseDriver = new ChromeDriver(chromeOptions);

        EventFiringDecorator<WebDriver> decorator = new EventFiringDecorator<>(new ModalCloseListener());
        WebDriver decoratedDriver = decorator.decorate(baseDriver);

        return decoratedDriver;
    }
}

