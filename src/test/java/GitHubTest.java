import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;

public class GitHubTest extends TestBase {

    @Test
    void checkIssueNameWithSimpleSelenideTest() {
        open("/qa-guru/qa_guru_14_10");
        $("[data-content='Issues']").click();
        $("[href='/qa-guru/qa_guru_14_10/issues/2']").shouldHave(text("Issue for Autotest"));
    }


    @Test
    void checkIssueNameWithLambdaTest() {

        step("Открытие страницы репозитория", () -> open("/qa-guru/qa_guru_14_10"));

        step("Переход во вкладку issues", () -> $("[data-content='Issues']").click());

        step("Проверка названия 'Issue for Autotest", () -> {
            $("[href='/qa-guru/qa_guru_14_10/issues/2']").shouldHave(text("Issue for Autotest"));
        });
    }


    @Test
    void checkIssueNameWithAnnotationStepTest() {
        WebSteps steps = new WebSteps();

        steps.openRepoPage();
        steps.OpenIssuesPage();
        steps.checkIssueName();

    }
}
