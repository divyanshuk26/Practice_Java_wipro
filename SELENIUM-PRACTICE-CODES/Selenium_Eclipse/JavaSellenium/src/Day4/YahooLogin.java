package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YahooLogin {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://login.yahoo.com/");

            // Enter email/username
            driver.findElement(By.id("login-username")).sendKeys("dkotangale123@gmail.com");
            driver.findElement(By.id("login-signin")).click();

            Thread.sleep(100000);

//            // Enter password
//            driver.findElement(By.id("login-passwd")).sendKeys("Noicepassword");
//            driver.findElement(By.id("login-signin")).click();

//            Thread.sleep(10000);
            System.out.println("Yahoo login successful");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
