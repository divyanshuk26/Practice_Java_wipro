package Day5;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.*;

public class MyntraCart2 {
    public static void main(String[] args)
            throws IOException, InterruptedException
    {
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
        props.load(fis);        
        String phone = props.getProperty("myntra.phone");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.myntra.com");

        // ✅ Login button
        driver.findElement(By.xpath("//span[text()='Profile']")).click();
        driver.findElement(By.xpath("//a[text()='login']")).click();

        // ✅ Phone number input
        driver.findElement(By.cssSelector("input[type='tel']")).sendKeys(phone);
        driver.findElement(By.cssSelector("div.submitBottomOption")).click();

        // ✅ Ab OTP manually dalna hai
        System.out.println("⚠️ Please enter OTP manually...");
        Thread.sleep(30000); // rukega OTP ke liye

        // ✅ Wait until search bar visible (OTP verify hone ke baad)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("desktop-searchBar")));

        // ✅ Product search
        List<String> products = new ArrayList<>();
        products.add("shoes");
        products.add("tshirt");
        products.add("watch");

        for (String product : products) {
            WebElement searchBox = driver.findElement(By.className("desktop-searchBar"));
            searchBox.clear();
            searchBox.sendKeys(product);
            driver.findElement(By.className("desktop-submit")).click();
            Thread.sleep(3000);
        }

        // ✅ Cart open
        driver.findElement(By.className("desktop-cart")).click();
        Thread.sleep(5000);

        driver.quit();
    }
}
