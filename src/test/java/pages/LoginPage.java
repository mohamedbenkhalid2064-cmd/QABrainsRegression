package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By email = By.id("email");
    By password = By.id("password");
    By loginBtn = By.xpath("//button[text()='Login']");

    public void login(String user, String pass) {
        driver.findElement(email).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    By firstProductAddBtn =
            By.xpath("(//button[contains(text(),'Add to cart')])[1]");
    //*[@id="cart"]/div[2]/button[2]/span

    public boolean isLoginSuccessful() {
        try {
            return driver.findElement(firstProductAddBtn).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
