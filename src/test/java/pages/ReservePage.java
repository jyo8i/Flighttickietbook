package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ReservePage {

    WebDriver driver;

    public ReservePage(WebDriver driver) {

        this.driver = driver;
    }

    By flights = By.xpath("//table[@class='table']//tr");

    By chooseFlightBtn = By.xpath("(//input[@value='Choose This Flight'])[1]");

    public boolean verifyFlightsDisplayed() {

        List<WebElement> list = driver.findElements(flights);

        return list.size() > 1;
    }

    public void printFirstFlightDetails() {

        List<WebElement> list = driver.findElements(flights);

        if (list.size() > 1) {

            System.out.println("First Flight Details:");

            System.out.println(list.get(1).getText());
        }
    }

    public void chooseFirstFlight() {

        driver.findElement(chooseFlightBtn).click();
    }
}