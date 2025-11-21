package manzherok.at.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class BasePage {

    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    public void openUrl(String url) {
        Selenide.open(url);
    }

    public String getTitle() {
        return Selenide.title();
    }

    public static void refresh() {
        Selenide.refresh();
    }

    public void jsClick(WebElement element) {
        Selenide.executeJavaScript("arguments[0].click();", element);
    }

    public static void areVisible(SelenideElement... elements) {
        for (SelenideElement element : elements) {
            element.shouldBe(
                    visible,
                    Duration.ofSeconds(5)
            );
        }
    }

    public static void areClickable(SelenideElement... elements) {
        for (SelenideElement element : elements) {
            element.shouldBe(
                    clickable,
                    Duration.ofSeconds(5)
            );
        }
    }

    public static SelenideElement buttonByInnerSpan(String text) {
        String xpath = String.format(
                "//span[contains(text(),'%s')]/parent::button", text
        );

        return $x(xpath);
    }

    public static void refreshDOM() {
        Selenide.executeJavaScript("location.reload()");

    }
}
