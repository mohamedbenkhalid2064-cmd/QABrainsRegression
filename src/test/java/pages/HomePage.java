package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By firstProductAddBtn =
            By.xpath("(//button[contains(text(),'Add to cart')])[1]");

    By cartBtn = By.xpath("//*[@id=\"ecommerce-header\"]/div/div/div/span");
    By checkoutBtn =
            By.xpath("//*[@id=\"cart\"]/div[2]/button[2]/span");

    public void addFirstProductToCart() {
        driver.findElement(firstProductAddBtn).click();
    }

    public void openCart() {
        driver.findElement(cartBtn).click();
    }
    public boolean isAddedToCartSuccessful() {
        try {
            return driver.findElement(checkoutBtn).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
