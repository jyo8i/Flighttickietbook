package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.ReservePage;

public class FlightSearchTest extends BaseClass {

    @Test
    public void searchFlights() {

        HomePage home = new HomePage(driver);

        home.selectFromCity("Boston");

        home.selectToCity("London");

        home.clickFindFlights();

        ReservePage reserve = new ReservePage(driver);

        Assert.assertTrue(reserve.verifyFlightsDisplayed());

        reserve.printFirstFlightDetails();
    }
}