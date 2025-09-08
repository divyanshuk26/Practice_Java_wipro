package Day4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class Demo2upload {
    public static void main(String[] args) {
//		System.setProperty("webdriver.chrome.driver","C:\\Users\\hp\\OneDrive\\Desktop\\Wipro\\SeleniumDemo\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            //Login page open
            driver.get("https://www.naukri.com/nlogin/login");

            driver.findElement(By.id("usernameField")).sendKeys("dkotangale123@gmail.com");
            driver.findElement(By.id("passwordField")).sendKeys("Divyanshu@26");
            driver.findElement(By.xpath("//button[text()='Login']")).click();

            Thread.sleep(5000); 
            driver.get("https://www.naukri.com/mnjuser/profile");

            Thread.sleep(5000);

            File resume = new File("C:\\Users\\ASUS\\Desktop\\Divyanshu-Kotangale-Resume.pdf");

            WebElement uploadInput = driver.findElement(By.id("attachCV"));
            uploadInput.sendKeys(resume.getAbsolutePath());

            Thread.sleep(5000);
            System.out.println("Resume uploaded successfully to naukri");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
