package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class AmazonCart {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
            props.load(fis);

            String email = props.getProperty("email");
            String password = props.getProperty("password");

            driver.manage().window().maximize();
            driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooghydrabk1-21%26ref%3Dnav_signin%26adgrpid%3D155259813593%26hvpone%3D%26hvptwo%3D%26hvadid%3D674893540034%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D18216807087435149604%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9299869%26hvtargid%3Dkwd-64107830%26hydadcr%3D14452_2316413%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");

            driver.findElement(By.id("ap_email")).sendKeys(email);
            driver.findElement(By.id("continue")).click();
            driver.findElement(By.id("ap_password")).sendKeys(password);
            driver.findElement(By.id("signInSubmit")).click();

            Thread.sleep(4000);
            System.out.println("Login successful");

            List<String> products = new ArrayList<>();
            products.add("laptop");
            products.add("headphones");
            products.add("wireless mouse");

            for (String product : products) {
                WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
                searchBox.clear();
                searchBox.sendKeys(product);
                driver.findElement(By.id("nav-search-submit-button")).click();
                Thread.sleep(2000);

                driver.findElement(By.cssSelector("span.a-size-medium.a-color-base.a-text-normal")).click();
                Thread.sleep(2000);

                driver.findElement(By.id("add-to-cart-button")).click();
                System.out.println(product + " added to cart");

                Thread.sleep(2000);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
