package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.time.Duration;

public class RegressionTest extends BaseTest {

    @Test(priority = 1)
    public void loginTest() {
        LoginPage login = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        login.login("test@qabrains.com", "Password123");
        Assert.assertTrue(login.isLoginSuccessful());
    }

    @Test(priority = 2)
    public void addToCartTest() {
        HomePage home = new HomePage(driver);
        home.addFirstProductToCart();
        home.openCart();
        Assert.assertTrue(home.isAddedToCartSuccessful());
    }
}
