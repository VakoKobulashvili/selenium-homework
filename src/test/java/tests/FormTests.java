package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PracticeFormPage;

@Epic("Forms")
@Feature("Practice Form")
public class FormTests extends BaseTest {

    @Test(description = "Fill and submit practice form")
    @Severity(SeverityLevel.CRITICAL)
    public void fillFormTest() {

        PracticeFormPage formPage = new PracticeFormPage(driver);
        formPage.open();
        formPage.fillForm();

        String popupText = formPage.getPopupText();

        Assert.assertTrue(popupText.contains("Vako Kobulashvili"));
        Assert.assertTrue(popupText.contains("vakokobulashvili@ibsu.edu.ge"));
        Assert.assertTrue(popupText.contains("Male"));
    }
}
