package Day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

    public static void main(String[] args) throws InterruptedException {

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\ASUS\\Desktop\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Create ChromeDriver instance
        WebDriver driver = new ChromeDriver();

        // Open Google
//        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        // Open Selenium docs in the same tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.selenium.dev/documentation/webdriver/getting_started/first_script/");
        Thread.sleep(2000);

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);

        System.out.println("Page Title: " + driver.getTitle());

        // Close browser completely
        driver.quit();
    }
}
