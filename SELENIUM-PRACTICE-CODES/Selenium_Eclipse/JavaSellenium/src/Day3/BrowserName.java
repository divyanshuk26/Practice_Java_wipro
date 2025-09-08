package Day3;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BrowserName {
    public static void main(String[] args) {
        
        // Set ChromeDriver path
//        System.setProperty("webdriver.chrome.driver", "C:\\Users\\ASUS\\Desktop\\selenium\\chromedriver-win64\\chromedriver.exe");
        // Start Chrome
        WebDriver driver = new ChromeDriver();

        // Get capabilities from driver
        Capabilities caps = ((RemoteWebDriver) driver).getCapabilities();

        // Fetch browser name and version
        String browserName = caps.getBrowserName();
        String browserVersion = caps.getBrowserVersion();

        System.out.println("Browser: " + browserName);
        System.out.println("Version: " + browserVersion);

        driver.quit();
    }


}