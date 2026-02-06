package page.implemenationTerms;

import com.codeborne.selenide.SelenideElement;
import page.BasePage;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ImplementTermsPage extends BasePage {
    // кнопка создания шаблона "+Добавить шаблон"
    private static final SelenideElement ADD_SAMPLE_BUTTON = $(byText("Добавить шаблон"));
    // поле выбора "Тип шаблона"
    private static final SelenideElement TYPE_SAMPLE_FIELD = $(byId("type"));
    // локатор кнопки "Создать шаблон"
    private static final SelenideElement CREATE_SAMPLE_BUTTON = $x(".//span[text() = 'Создать шаблон']");

    // создание шаблона
    public final CreateSample sampleIsCreated(String sample) {
        ADD_SAMPLE_BUTTON.shouldBe(visible).click();
        TYPE_SAMPLE_FIELD.shouldBe(visible).click();
        nameSample(sample).shouldBe(visible).click();
        CREATE_SAMPLE_BUTTON.shouldBe(visible).click();
        return new CreateSample();
    }

    // локатор для Рассрочка, Ипотека, Льгота
    private SelenideElement nameSample(String name) {
          return $x(".//div[@title = '"+ name +"']");
    }
}
