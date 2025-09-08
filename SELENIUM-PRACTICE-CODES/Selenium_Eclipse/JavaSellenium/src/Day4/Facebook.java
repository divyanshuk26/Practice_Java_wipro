package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://www.facebook.com/");

            // Enter email/phone
            driver.findElement(By.id("dviaynshukotangale1")).sendKeys();

            driver.findElement(By.id("pass")).sendKeys("thisismystrongpassword");

            driver.findElement(By.name("login")).click();

            Thread.sleep(5000);
            System.out.println("Facebook login successful");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
