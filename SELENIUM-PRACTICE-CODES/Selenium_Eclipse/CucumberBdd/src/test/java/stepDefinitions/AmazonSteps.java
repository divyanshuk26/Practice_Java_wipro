package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;


public class AmazonSteps {
    WebDriver driver;

    @Given("User is on Amazon homepage")
    public void user_is_on_amazon_homepage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        System.out.println("Amazon Homepage Opened");
    }

    @When("User navigates to login page")
    public void user_navigates_to_login_page() {
        driver.findElement(By.id("nav-link-accountList")).click();
        System.out.println("Navigated to Login Page");
    }

    @When("User enters email and password")
    public void user_enters_email_and_password() {
        driver.findElement(By.id("ap_email")).sendKeys("8668729413"); // update if needed
        driver.findElement(By.id("continue")).click();
        System.out.println("Email Entered");

        driver.findElement(By.id("ap_password")).sendKeys("anshudivya");
        System.out.println("Password Entered");
    }

    @When("Clicks on login button")
    public void clicks_on_login_button() {
        driver.findElement(By.id("signInSubmit")).click();
        System.out.println("Clicked Login Button");
    }

    @Then("Amazon home page should be displayed")
    public void amazon_home_page_should_be_displayed() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        if (title.contains("Amazon")) {
            System.out.println("Login Successful (Maybe)!");
        } else {
            System.out.println("Login Failed!");
        }

        driver.quit();
    }
}
