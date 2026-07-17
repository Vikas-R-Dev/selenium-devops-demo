package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleTitle() {

        driver.get("https://www.google.com");

        String actualTitle = driver.getTitle();

        System.out.println("Page Title : " + actualTitle);

        Assert.assertTrue(actualTitle.contains("Google"));

    }

}