package com.qentelli.mavenDemo.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qentelli.mavenDemo.base.BaseTest;
import com.qentelli.mavenDemo.pages.LoginPage;
import com.qentelli.mavenDemo.utils.CSVReader;
import com.qentelli.mavenDemo.utils.ScreenshotUtils;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        String path =
                System.getProperty("user.dir")
                + "/src/main/resources/testdata/LoginData.csv";

        return CSVReader.readCSV(path);
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username,
                            String password,
                            String expectedResult) {
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(username, password);

        if (expectedResult.equalsIgnoreCase("valid")) {

            Assert.assertEquals(
                    loginPage.getProductsTitle(),
                    "Products");

            System.out.println(
                    "Valid Login Passed");
        }

        else {
        	
        	
        	Assert.assertTrue(
        		    loginPage.getErrorMessage()
        		    .contains("Epic sadface"));


            ScreenshotUtils.captureScreenshot(
                    driver,
                    "InvalidLogin");

            System.out.println(
                    "Invalid Login Passed");
        }
    }
}