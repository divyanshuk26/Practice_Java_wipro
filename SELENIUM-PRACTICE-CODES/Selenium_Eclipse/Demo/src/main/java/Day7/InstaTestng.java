package Day7;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class InstaTestng {

    WebDriver driver;
    Properties props;
    String username;  
    String password;   

    @BeforeClass
    public void setup() throws IOException {
        props = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
        props.load(fis);
        username = props.getProperty("insta.username");
        password = props.getProperty("insta.password");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.instagram.com/");
    }

    @Test(priority = 1)
    public void verifyLogin() throws InterruptedException {
        
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click(); 
        driver.findElement(By.xpath("//button[normalize-space()='Not now'] | //div[@role='button' and normalize-space()='Not now']")).click();
    }
    
    @Test(priority = 2)
    public void makingPost() throws InterruptedException {
    	 driver.findElement(By.xpath("//span[text()='Create']/ancestor::a")).click();
    	driver.findElement(By.xpath("//*[@id=\"mount_0_0_/S\"]/div/div/div[2]/div/div/div[1]/div[1]/div[2]/div/div/div/div/div[2]/div[7]/div/span/div/div/div/div[1]/a[1]/div[1]/div/div/div[2]/div/div/span")).click();
    	driver.findElement(By.xpath("/html/body/div[6]/div[1]/div/div[3]/div/div/div/div/div/div/div/div[2]/div[1]/div/div/div[2]/div/button")).sendKeys("C:\\Users\\ASUS\\Downloads\\IMG_5776 (1).JPG");
    }

    @AfterClass
    public void tearDown() {
//        driver.quit();
    }
}
