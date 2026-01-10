package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PracticeFormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    public void fillForm() {
        driver.findElement(By.id("firstName")).sendKeys("Vako");
        driver.findElement(By.id("lastName")).sendKeys("Kobulashvili");
        driver.findElement(By.id("userEmail")).sendKeys("vakokobulashvili@ibsu.edu.ge");
        driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click();
        driver.findElement(By.id("userNumber")).sendKeys("5980000000");
        driver.findElement(By.id("dateOfBirthInput")).sendKeys("12 Jun 2007\n");

        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Chemistry");
        subjects.sendKeys(Keys.ENTER);

        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();
        driver.findElement(By.id("currentAddress")).sendKeys("Gori, Tbilisi");

        driver.findElement(By.id("state")).click();
        driver.findElement(By.xpath("//div[contains(text(),'Uttar Pradesh')]")).click();

        driver.findElement(By.id("city")).click();
        driver.findElement(By.xpath("//div[contains(text(),'Agra')]")).click();

        driver.findElement(By.id("submit")).click();
    }

    public String getPopupText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
        return driver.findElement(By.className("modal-content")).getText();
    }
}
