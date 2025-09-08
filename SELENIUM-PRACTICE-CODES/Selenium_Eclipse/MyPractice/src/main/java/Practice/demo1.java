package Practice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class demo1 {

	WebDriver driver;
	
@BeforeTest
public void initilizeBrowser() throws InterruptedException {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(3000);
}
@Test
public void titleCheck() {
	String expectedValue = "OrangeHRM";
	String actualValue = driver.getTitle();
	System.out.println(actualValue);
	SoftAssert sa = new SoftAssert();
	sa.assertEquals(actualValue, expectedValue, "title not matched");
	sa.assertAll();
}
@Test
@Parameters({"username", "password"})
public void userLogin(String username, String password) {
	driver.findElement(By.name("username")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.xpath(//)")).click();
}
//@Test
//public void 
@AfterClass
public void teardown() {
	driver.quit();
}
}
