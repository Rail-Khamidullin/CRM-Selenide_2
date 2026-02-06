package web;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;
import io.qameta.allure.Step;
import page.BasePage;

public class MainPage extends BasePage {

    public static SelenideElement MEETING = $x(".//a[text() = 'Дела']");
    public static SelenideElement CONTACTS = $x("//a[text() = 'Контакты']");
    public static SelenideElement INTERESTS = $x("//a[text() = 'Лиды']");
    public static SelenideElement IMPL_TERMS = $x("//a[text() = 'Конструктор УР']");
    public static SelenideElement SERVICES = $x("//div[contains(@data-menu-id, 'Сервисы')]");

    // универсальный локатор для блока сущностей в таблице слева
    public static SelenideElement entityElement(String entity) {
        return $x(".//a[text() = '"+ entity +"']");
    }

    // проверяем отображение выбранной сущности и тапаем на неё
    @Step("Открытие сущности")
    @Override
    public <T extends BasePage> T openPage(SelenideElement pageElement, Class<T> pageClass) {
        return super.openPage(pageElement, pageClass);
    }
}
