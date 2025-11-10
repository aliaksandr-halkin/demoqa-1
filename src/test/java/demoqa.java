

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.logevents.SelenideLogger;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import java.io.File;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class demoqa {
    static void beforeAll() {
        //Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1920x1080";
        //Configuration.holdBrowserOpen = true;  //похоже в новых версиях функция не работает, вместо неё sleep(600_000)


    }

    @Test
    void demoqaTest() {
        String userName = "Alex";

        open("https://demoqa.com/automation-practice-form");
        $(".practice-form-wrapper").shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove()");  //выполнение скрипта в браузере, тк селенидом удалять нельзя. удаление рекламы
        executeJavaScript("$('#footer').remove()");  //удаление футера кот мешает нажать submit

        $("#firstName").setValue(userName);
        $("#lastName").setValue("Egorov");
        $("#userEmail").setValue("eee@jg.rh");
        $("#userNumber").setValue("1234567890");
        $("#currentAddress").setValue("Some adress 1");
        $("#gender-radio-1").parent().click(); //указать родитель, тк иначе тест находит в дереве другое значение
        // $("#genterWrapper).$(byText("Other")).click();   //еще один вариант выбора
        $("#hobbies-checkbox-1").parent().click();
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("July");
        $(".react-datepicker__year-select").selectOption("1983");

        $(".react-datepicker__day--030:not(.react-datepicker__day--outside-month)").click();
        //   $x("//*[@class='react-datepicker__day--030'][not(contains(@class, 'react-datepicker__day--outside-month'))]").click();
        $("#subjectsInput").setValue("math").pressEnter();
        $("#uploadPicture").uploadFromClasspath("1.png");
        // $("#uploadPicture").uploadFile(new File("src\test\resources\1.png"));
        $("#state").click();
        $("#stateCity-wrapper").$(byText("NCR")).click();
        //$("#react-select-3-option-0").click(); //второй вариант - в девтулз поставить break-on/subtree modifications на начале дерева, потом выбрать из выпадашки вариант и посмотреть его id
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Delhi")).click();
        $("#submit").click();
        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        sleep(600_000);


    }
}
