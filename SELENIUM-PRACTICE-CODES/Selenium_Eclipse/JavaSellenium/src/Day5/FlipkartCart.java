package Day5;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;

public class FlipkartCart {
    public static void main(String[] args)
            throws IOException, InterruptedException
    {
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
        props.load(fis);
        String phoneNumber = props.getProperty("flipkart.phone");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.flipkart.com");
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        WebElement phoneBox = driver.findElement(By.cssSelector("#container > div > div.VCR99n > div > div.Sm1-5F.col.col-3-5 > div > form > div.I-qZ4M.vLRlQb > input"));
        phoneBox.sendKeys(phoneNumber);
        driver.findElement(By.cssSelector("#container > div > div.VCR99n > div > div.Sm1-5F.col.col-3-5 > div > form > div.LSOAQH > button")).click();

        Thread.sleep(30000);

        List<String> products = new ArrayList<>();
        products.add("laptop");
        products.add("headphones");
        products.add("wireless mouse");

        for (String product : products) {
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.clear();
            searchBox.sendKeys(product);
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();
            Thread.sleep(2000);
        }

        driver.findElement(By.cssSelector("a[href='/viewcart?otracker=Cart_Icon_Click']")).click();
        Thread.sleep(5000);

        driver.quit();
        
    }
}
