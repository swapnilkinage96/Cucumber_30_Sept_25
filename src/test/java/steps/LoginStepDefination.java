package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.*;

public class LoginStepDefination {
    public static WebDriver driver;

    @Given("Open sauce demo application")
    public void open_sauce_demo_application() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("Enter username in username textbox")
    public void enter_username_in_username_textbox() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
    }

    @Then("Login button should display")
    public void login_button_should_display() {
        WebElement loginbutton = driver.findElement(By.id("login-button"));
        Assert.assertTrue(loginbutton.isDisplayed());
    }

}
