package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class LaunchTest extends BaseClass {

    @Test
    public void launchApplication() {

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("BlazeDemo"));
    }
}