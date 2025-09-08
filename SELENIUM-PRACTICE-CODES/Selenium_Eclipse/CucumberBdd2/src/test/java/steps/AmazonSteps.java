package steps;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;

public class AmazonSteps {

    WebDriver driver;

    @Given("User is on Amazon login page")
    public void user_is_on_amazon_login_page() {
    	 driver =new ChromeDriver();
 		driver.manage().window().maximize();
 		driver.get("https://www.amazon.in");   
         driver.findElement(By.id("nav-link-accountList")).click();
        }

    @When("User enters valid username {string} and password {string}")
    public void user_enters_valid_username_and_password(String username, String password) throws InterruptedException  {
    	 driver.findElement(By.id("ap_email_login")).sendKeys(username);
	        driver.findElement(By.id("continue")).click();
	        Thread.sleep(5000);
	        driver.findElement(By.id("ap_password")).sendKeys(password);
	           }

    @When("clicks on Login button")
    public void clicks_on_login_button() {
       driver.findElement(By.id("signInSubmit")).click();
    }

    @Then("User should be navigated to the account page")
    public void user_should_be_navigated_to_the_account_page() {
    	if (driver.findElements(By.id("nav-link-accountList")).size() > 0) {
            System.out.println("  Login Successful");
        } else {
            System.out.println(" Login Failed");
        }
    }

    @Then("a success message should be displayed")
    public void a_success_message_should_be_displayed() {
        System.out.println("successful Done!");
        driver.quit();
    }
}