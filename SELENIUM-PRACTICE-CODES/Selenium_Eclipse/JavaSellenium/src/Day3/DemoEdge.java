package Day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class DemoEdge {

    public static void main(String[] args) throws InterruptedException {

        // Set EdgeDriver path
        System.setProperty("webdriver.edge.driver", "C:\\Users\\ASUS\\Desktop\\selenium\\edgedriver_win64\\msedgedriver.exe");

        // Create EdgeDriver instance
        WebDriver driver = new EdgeDriver();

        // Open Google
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        // Open Selenium documentation
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.selenium.dev/documentation/webdriver/getting_started/first_script/");
        Thread.sleep(2000);

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);

        // Print title
        System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        driver.close();
    }
}
