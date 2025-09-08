package Day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoFirefox {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.gecko.driver", "C:\\Users\\ASUS\\Desktop\\selenium\\firefox\\geckodriver.exe");

        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.google.com");
        Thread.sleep(2000);

        // Open Selenium documentation
        driver.get("https://github.com/mozilla/geckodriver/releases");
        Thread.sleep(2000);

        // Open Flipkart
        driver.get("https://www.flipkart.com/");
        Thread.sleep(7000);

        // Print title
        System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        driver.close();
    }
}
