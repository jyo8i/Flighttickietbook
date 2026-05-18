package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {

        this.driver = driver;
    }

    By name = By.id("inputName");

    By address = By.id("address");

    By city = By.id("city");

    By state = By.id("state");

    By zipCode = By.id("zipCode");

    By cardType = By.id("cardType");

    By creditCardNumber = By.id("creditCardNumber");

    By purchaseFlightBtn = By.xpath("//input[@value='Purchase Flight']");

    public void enterPassengerDetails() {

        driver.findElement(name).sendKeys("Jyoti");

        driver.findElement(address).sendKeys("Bhubaneswar");

        driver.findElement(city).sendKeys("Bhubaneswar");

        driver.findElement(state).sendKeys("Odisha");

        driver.findElement(zipCode).sendKeys("751001");

        driver.findElement(creditCardNumber).sendKeys("123456789");
    }

    public void clickPurchaseFlight() {

        driver.findElement(purchaseFlightBtn).click();
    }

    public boolean verifyBookingConfirmation() {

        return driver.getPageSource().contains("Thank you for your purchase today!");
    }
}