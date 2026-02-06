
import com.codeborne.selenide.SelenideElement;
import constants.Constants;
import data.InitialData;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import page.BasePage;
import page.addAgreements.AddAgreementsPage;
import page.implemenationTerms.ImplementTermsPage;
import page.notifications.NotificationsPage;
import page.payments.PaymentsPage;
import web.MainPage;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static web.MainPage.entityElement;

// открытие сущностей на просмотр
public class TestOpenEntities extends SingleAuthSelenidePage {

    // создание экземпляра класса с главной страницей
    private static final MainPage mainPage = new MainPage();

    static Stream<Arguments> entitiesData() {
        return Stream.of(
//                arguments(DashboardPage.class, entityElement("Дашборды"), "", "Создать дашборд", false, false),
//                arguments(MeetingPage.class, entityElement("Дела"), "Дела", "Создать Дело", true, false),
//                arguments(ContactsPage.class, entityElement("Контакты"), "Контакты", "Создать Контакт", true, false),
//                arguments(InterestsPage.class, entityElement("Лиды"), "Лиды", "Создать Лид", true, false),
//                arguments(DealsPage.class, entityElement("Сделки"), "Сделки", "", true, false),
                arguments(AddAgreementsPage.class, entityElement("Доп. соглашения"), "Дополнительные соглашения", "", true, false),
                arguments(ImplementTermsPage.class, entityElement("Конструктор УР"), "Условия реализации", "Добавить шаблон", true, true),
//                arguments(MortgagePage.class, entityElement("Ипотека"), "Ипотека", "", true, false),
//                arguments(SettlementsPage.class, entityElement("Заселение"), "Заселение", "", true, true),
//                arguments(TradeInPage.class, entityElement("Трейд-ин"), "Трейд-ин", "", true, false),
//                arguments(SberCityPage.class, entityElement("СберСити+"), "СберСити+", "", true, false),
//                arguments(ScoringPage.class, entityElement("Скоринг"), "Скоринг", "Создать Скоринг", true, false),
//                arguments(InfometricsPage.class, entityElement("Инфометрика"), "CSI Ипотека", "", true, true),
//                arguments(CatalogPage.class, entityElement("Каталог"), "Каталог", "Все объекты", false, false),
//                arguments(ImportPage.class, entityElement("Импорт ОН'"), "Импорт ОН", "", false, false),
//                arguments(AgreementsPage.class, entityElement("Согласования"), "Согласования", "", true, false),
//                arguments(CalendarPage.class, entityElement("Календарь"), "Календарь", "Создать Дело", false, true),
                arguments(PaymentsPage.class, entityElement("Платежи"), "Платежи", "", true, false),
                arguments(NotificationsPage.class, entityElement("Уведомления"), "Уведомления", "Настроить мои уведомления", true, true)
        );
    }

    @ParameterizedTest(name = "Проверка открытия сущности: {2}")
    @MethodSource("entitiesData")
    public void testOpenEntities(Class<? extends BasePage> pageClass,  // класс сущности
                                 SelenideElement nameEntity,           // локатор сущности
                                 String entityTitle,                   // заголовок сущности
                                 String actionButton,                  // кнопка действия в сущности
                                 boolean tableVisible,                 // есть ли таблица в сущности
                                 boolean blocks) {                     // есть ли доп. блоки в сущности

        // выбор сущности
        BasePage openEntity = mainPage.openPage(nameEntity, pageClass);

        assertAll("Сущности открываются на просмотр и соответствуют ТЗ",
                () -> assertEquals(entityTitle, openEntity.getTitle(entityTitle),
                        "Заголовок выбранной сущности = '" + entityTitle + "'"),
                () -> assertEquals(actionButton, openEntity.getCreateButtonText(actionButton),
                        "Должна отображаться кнопка действия: '" + actionButton + "'"),
                () -> assertEquals(tableVisible, openEntity.tableIsVisible(),
                        "Должно быть отображение таблицы на странице = '" + tableVisible + "'"),
                () -> assertEquals(Constants.TEXT_COLOR_ENTITY, openEntity.getColorTextEntity(nameEntity),
                        "Цвет кнопки выбранной сущности должен быть = '" + nameEntity + "'"),
                () -> assertEquals(blocks, openEntity.tabsIsVisible(entityTitle),
                        "Открытие блоков в сущности: '" + blocks + "'")
        );
    }
}
