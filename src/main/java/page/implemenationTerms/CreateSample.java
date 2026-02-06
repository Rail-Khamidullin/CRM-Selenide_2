package page.implemenationTerms;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class CreateSample {
    // локатор кнопки "Редактировать"
    private static final SelenideElement EDIT_BUTTON = $(byText("Редактировать"));
    // локатор кнопки "В архив"
    private static final SelenideElement ARCHIVE_BUTTON = $(byText("В архив"));

    @Step("Проверка, что шаблон условий реализаций создан")
    public boolean checkInstallmentPlan() {
        try {
            if (EDIT_BUTTON.shouldBe(visible).isDisplayed() &&
                    ARCHIVE_BUTTON.shouldBe(visible).isDisplayed()) {
                return true;
            } else {
                return false;
            }
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось создать шаблон", e);
        }
    }
}
