package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderDemo {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        // Correct WebDriverManager setup
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(dataProvider = "search-data")
    public void searchInGoogle(String query) {
        driver.get("https://www.google.com");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(query);
        searchBox.submit();
        System.out.println("Searched for: " + query);
    }

    @DataProvider(name = "search-data")
    public Object[][] searchDataProvider() {
        return new Object[][] {
            {"Selenium TestNG example"},
            {"WebDriver DataProvider example"},
            {"Google Automation"}
        };
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
