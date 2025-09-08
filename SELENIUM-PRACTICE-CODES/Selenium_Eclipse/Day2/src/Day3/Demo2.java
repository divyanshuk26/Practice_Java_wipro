package Day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
    public static void main(String[] args) throws InterruptedException {

//    	 System.setProperty("webdriver.chrome.driver",
//                 "C:\\Users\\ASUS\\Desktop\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");


        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        System.out.println("hello");

        // Open Google
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        System.out.println("hello");
        driver.get("https://www.facebook.com");
        Thread.sleep(2000);

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.youtube.com");
        Thread.sleep(5000);

        driver.quit();
    }
}
