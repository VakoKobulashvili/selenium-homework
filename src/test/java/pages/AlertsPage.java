package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By textboxTab = By.cssSelector("a[href='#Textbox']");
    private By alertButton = By.cssSelector("button.btn.btn-info");
    private By resultText = By.id("demo1");

    public void open() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    public void openTextboxAlert() {
        driver.findElement(textboxTab).click();
        driver.findElement(alertButton).click();
    }

    public void enterNameAndAccept(String name) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(name);
        alert.accept();
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}
