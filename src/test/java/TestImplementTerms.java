
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import page.implemenationTerms.ImplementTermsPage;
import web.MainPage;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static web.MainPage.IMPL_TERMS;

public class TestImplementTerms extends SingleAuthSelenidePage {

    // создание экземпляра класса с главной страницей
    private static final MainPage mainPage = new MainPage();

    static Stream<Arguments> implementTerms() {
        return Stream.of(
                arguments("Рассрочка"),
                arguments("Ипотека"),
                arguments("Льгота")
        );
    }

    @ParameterizedTest(name = "Проверка создания шаблона: {0}")
    @MethodSource("implementTerms")
    public void ImplementTermsTest(String sample) {
        // выбор сущности "Конструктор УР"
        ImplementTermsPage openEntity = mainPage.openPage(IMPL_TERMS, ImplementTermsPage.class);
        // создание шаблона
        boolean actualSample = openEntity.sampleIsCreated(sample).checkInstallmentPlan();
        assertAll("Создание шаблона в 'Конструктор УР'",
            () -> assertTrue(actualSample, "Шаблон условий реализации в '"+ sample +"' добавлен")
        );
    }
}
