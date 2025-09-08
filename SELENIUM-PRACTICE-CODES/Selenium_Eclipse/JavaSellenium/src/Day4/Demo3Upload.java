package Day4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class Demo3Upload {
    public static void main(String[] args) {
//		System.setProperty("webdriver.chrome.driver","C:\\Users\\hp\\OneDrive\\Desktop\\Wipro\\SeleniumDemo\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    	 Properties props = new Properties();
    	 WebDriver driver = new ChromeDriver();
       		//props
        try {
        	FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
            props.load(fis);
            String email = props.getProperty("naukri.email");
            String password = props.getProperty("naukri.password");
            String resumePath = props.getProperty("resume.path");
            String chromeDriverPath = props.getProperty("chromedriver.path");
            driver.manage().window().maximize();
            //Login page open
            driver.get("https://www.naukri.com/nlogin/login");

            driver.findElement(By.id("usernameField")).sendKeys(email);
            driver.findElement(By.id("passwordField")).sendKeys(password);
            driver.findElement(By.xpath("//button[text()='Login']")).click();

            Thread.sleep(5000); 
            driver.get("https://www.naukri.com/mnjuser/profile");

            Thread.sleep(5000);

            File resume = new File(resumePath);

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
