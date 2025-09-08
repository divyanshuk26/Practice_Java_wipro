package Day6;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.*;

public class PharmacyManagement{
	public static void main(String[] args)throws IOException, InterruptedException{
		Properties props = new Properties();
       FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
        props.load(fis);        
        String email = props.getProperty("apollo.email");
        String password = props.getProperty("apollo.password");
        
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));     
        driver.get("https://www.apollopharmacy.in/");
        driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div/div[3]/ul/li[3]/div/span[2]")).click();
        driver.findElement(By.xpath("/html/body/div[8]/div[2]/div/div[2]/div/div[2]/form/div[1]/div[2]/div/input")).sendKeys(email);
        driver.findElement(By.xpath("/html/body/div[8]/div[2]/div/div[2]/div/div[2]/form/div[1]/div[2]/button/span/i")).click();
        Thread.sleep(10000);
        driver.findElement(By.xpath("/html/body/div[8]/div[2]/div/div[2]/div/div[2]/div/div[2]/button/span/i")).click(); //otp arrow click
        driver.findElement(By.xpath("//*[@id=\"fixedHeaderCT\"]/div/div[2]/div[1]/ul/li[2]/a")).click(); //navigate doctor
        driver.findElement(By.xpath("//*[@id=\"mainContainerCT\"]/div[1]/div[5]/div/div/div[1]/a/div/img")).click();
        driver.findElement(By.xpath("//*[@id=\"mainContainerCT\"]/div[1]/div[2]/div[5]/a[1]/div[2]/div/button")).click();
//        driver.findElement(By.xpath(password))
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("ap_password")).sendKeys(password);
        driver.findElement(By.id("signInSubmit")).click();
        List<String> products = new ArrayList<>();
        products.add("laptop");
        products.add("headphones");
        products.add("wireless mouse");
        for (String product : products) {
            
            WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
            searchBox.clear();
            searchBox.sendKeys(product);
            driver.findElement(By.id("nav-search-submit-button")).click();
            driver.findElement(By.cssSelector("#a-autoid-3-announce")).click(); 
            Thread.sleep(3000);
            }

        
//        driver.findElement(By.id("add-to-cart-button")).click();
//        Thread.sleep(5000);  
//       
//        driver.quit();
        driver.findElement(By.id("nav-cart")).click();
        Thread.sleep(5000);
        

        driver.quit();
	}
}




