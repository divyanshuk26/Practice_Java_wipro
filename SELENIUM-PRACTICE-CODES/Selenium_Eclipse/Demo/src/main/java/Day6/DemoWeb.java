package Day6;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWeb {
	public static void main(String[] args)
			throws IOException, InterruptedException
	{
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));     
        driver.get("https://demoqa.com/automation-practice-form");  
        driver.findElement(By.xpath("//*[@id=\"firstName\"]")).sendKeys("Divyanshu");
        driver.findElement(By.xpath("//*[@id=\"lastName\"]")).sendKeys("Kotangale");
        driver.findElement(By.xpath("//*[@id=\"userEmail\"]")).sendKeys("Divyanshu123@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"genterWrapper\"]/div[2]/div[1]/label")).click();
        driver.findElement(By.xpath("//*[@id=\"userNumber\"]")).sendKeys("8668729413");// number
        //driver.findElement(By.xpath("//*[@id=\"dateOfBirthInput\"]")).click();
        driver.findElement(By.id("dateOfBirthInput")).click();
        driver.findElement(By.className("react-datepicker__month-select")).click();
         
        driver.findElement(By.xpath("//option[text()='April']")).click();
        Thread.sleep(3000);
         
        driver.findElement(By.className("react-datepicker__year-select")).click();
         
        driver.findElement(By.xpath("//option[text()='2003']")).click();
        Thread.sleep(3000);
         
        driver.findElement(By.xpath("//*[@id='dateOfBirth']/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div[4]")).click();
        //dob ends
        WebElement subject = driver.findElement(By.id("subjectsInput"));
		subject.sendKeys("English");
		subject.sendKeys(Keys.DOWN , Keys.ENTER);
        driver.findElement(By.xpath("//*[@id=\"hobbiesWrapper\"]/div[2]/div[1]/label")).click();
        driver.findElement(By.xpath("//*[@id=\"uploadPicture\"]")).sendKeys("C:\\Users\\ASUS\\Desktop\\GfoTIy_XwAABAT8.jpg");
        driver.findElement(By.xpath("//*[@id=\"currentAddress\"]")).sendKeys("pune maharashtra");
        WebElement State = driver.findElement(By.id("react-select-3-input"));
        State.sendKeys("NCR");
        State.sendKeys(Keys.DOWN, Keys.ENTER);
        WebElement City = driver.findElement(By.id("react-select-4-input"));
        City.sendKeys("Delhi");
        City.sendKeys(Keys.DOWN, Keys.ENTER);
        
        driver.findElement(By.xpath("//button[@id='submit']")).click();

        Thread.sleep(5000);

        driver.quit();
        System.out.println("form sucessfully submitted");
	}
}