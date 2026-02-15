package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.*;

public class LoginStepsDefination {
    public static WebDriver driver;

    @Given("Open sauce demo application")
    public void open_sauce_demo_application() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

//    @When("Enter username in username textbox")
//    public void enter_username_in_username_textbox() {
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//    }

    //    @And("Enter password in password textbox")
//    public void enterPasswordInPasswordTextbox() {
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//
//    }

    @When("Enter username {string} in username textbox")
    public void enterUsernameInUsernameTextbox(String username) {
        driver.findElement(By.id("user-name")).sendKeys(username);
    }

    @But("Enter password {string} in password textbox")
    public void enterPasswordInPasswordTextbox(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @Then("Login button should display")
    public void login_button_should_display() {
        WebElement loginbutton = driver.findElement(By.id("login-button"));
        Assert.assertTrue(loginbutton.isDisplayed());
    }

    @When("click on login button")
    public void clickOnLoginButton() {
        driver.findElement(By.id("login-button")).click();
    }
}
