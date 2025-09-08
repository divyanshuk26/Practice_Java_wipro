package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.util.Properties;

public class Amazon {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            // Load properties file
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
            props.load(fis);

            String email = props.getProperty("email");
            String password = props.getProperty("password");

            driver.manage().window().maximize();

            // Open Amazon login page
            driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooghydrabk1-21%26ref%3Dnav_ya_signin%26adgrpid%3D155259813593%26hvpone%3D%26hvptwo%3D%26hvadid%3D674893540034%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D3733006063747923140%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9299869%26hvtargid%3Dkwd-64107830%26hydadcr%3D14452_2316413%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
            Thread.sleep(2000);

            // Enter email/phone
            driver.findElement(By.id("ap_email")).sendKeys(email);
            driver.findElement(By.id("continue")).click();

//            Thread.sleep(5000);

            // Enter password
            driver.findElement(By.id("ap_password")).sendKeys(password);
            driver.findElement(By.id("signInSubmit")).click();

            Thread.sleep(5000);
            System.out.println("Amazon login successful");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
