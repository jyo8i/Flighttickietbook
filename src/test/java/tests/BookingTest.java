package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.PurchasePage;
import pages.ReservePage;

public class BookingTest extends BaseClass {

    @Test
    public void bookFlight() {

        HomePage home = new HomePage(driver);

        home.selectFromCity("Boston");

        home.selectToCity("London");

        home.clickFindFlights();

        ReservePage reserve = new ReservePage(driver);

        reserve.chooseFirstFlight();

        PurchasePage purchase = new PurchasePage(driver);

        purchase.enterPassengerDetails();

        purchase.clickPurchaseFlight();

        Assert.assertTrue(purchase.verifyBookingConfirmation());

        System.out.println("Flight Booking Successful");
    }
}