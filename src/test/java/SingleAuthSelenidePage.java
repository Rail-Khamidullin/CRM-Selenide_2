import browser.ConfigurationBrowser;
import com.codeborne.selenide.Selenide;
import data.InitialData;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import web.AutorizationPage;

abstract public class SingleAuthSelenidePage {
    // Статический блок для однократной инициализации
    static {
        ConfigurationBrowser config = new ConfigurationBrowser(InitialData.AUTH_PAGE_URL);
        config.configuration();
    }

    @BeforeAll
    static void authBeforeAll() {
        AutorizationPage autorizationPage = new AutorizationPage(InitialData.AUTH_PAGE_URL);
        autorizationPage.authorization(
                InitialData.REGISTRATION_EMAIL,
                InitialData.REGISTRATION_PASSWORD
        );
    }

    @AfterAll
    public static void tearDown() {
        Selenide.closeWebDriver();
    }
}
