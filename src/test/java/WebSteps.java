import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class WebSteps {

    @Step("Открытие страницы репозитория")
    public void openRepoPage() {
        open("/qa-guru/qa_guru_14_10");
    }

    @Step("Переход во вкладку issues")
    public void OpenIssuesPage() {
        $("[data-content='Issues']").click();
    }

    @Step("Проверка названия 'Issue for Autotest'")
    public void checkIssueName() {
        $("[href='/qa-guru/qa_guru_14_10/issues/2']").shouldHave(text("Issue for Autotest"));
    }
}
