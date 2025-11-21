package manzherok.at.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ex.ElementNotFound;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.executeJavaScript;

//FIXME переопределить под свою страницу
public class ModalCloseListener implements WebDriverListener {

    private static final Logger log = LoggerFactory.getLogger(ModalCloseListener.class);

    @Override
    public void beforeClick(WebElement element) {
        closeModalIfPresent();
    }

    @Override
    public void beforeSendKeys(WebElement element, CharSequence... keysToSend) {
        closeModalIfPresent();
    }

    private void closeModalIfPresent() {
        var modal = $x("//div[contains(@class, 'Modal_close')]");

        if (modal.exists() && modal.is(com.codeborne.selenide.Condition.visible)) {
            try {
                var close = $x("//div[@id='root']");

                if (modal.exists() && modal.isDisplayed()) {
                    log.info("[WEBDRIVER] Закрываю модальное окно");
                    modal.shouldBe(
                            Condition.visible,
                            Duration.ofSeconds(5)
                    );

                    try {
                        close.click(ClickOptions.withOffset(10, 15));
                    } catch (ElementClickInterceptedException e) {
                        executeJavaScript("arguments[0].click();", modal);
                    }

                    modal.shouldNotBe(
                            Condition.visible,
                            Duration.ofSeconds(3)
                    );

                    modal.shouldNotBe(
                            Condition.exist,
                            Duration.ofSeconds(10)
                    );
                }

            } catch (NoSuchElementException | ElementNotFound e) {
                log.debug("Модальное окно не найдено, продолжаем выполнение");
            } catch (Exception e) {
                log.info("[WEBDRIVER] Не удалось закрыть модальное окно: {}", e.getMessage());
            }
        }
    }
}
