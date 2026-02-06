
import browser.ConfigurationBrowser;
import data.InitialData;
import org.junit.jupiter.api.BeforeEach;
import web.AutorizationPage;

abstract public class PerAuthSelenidePage {

//     Выполняется перед КАЖДЫМ тестом
    @BeforeEach
    public void authBeforeEachTest() {
        // Конфигурация браузера
        ConfigurationBrowser config = new ConfigurationBrowser(InitialData.AUTH_PAGE_URL);
        config.configuration();

        // Авторизация
        AutorizationPage autorizationPage = new AutorizationPage(InitialData.AUTH_PAGE_URL);
        autorizationPage.authorization(
                InitialData.REGISTRATION_EMAIL,
                InitialData.REGISTRATION_PASSWORD
        );
    }
}
