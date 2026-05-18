package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class FailureHandlingTest extends BaseClass {

    @Test
    public void invalidValidation() {

        String title = driver.getTitle();

        System.out.println("Actual Title: " + title);

        // Correct validation
        Assert.assertEquals(title, "BlazeDemo");

        System.out.println("Title Validation Passed");
    }
}