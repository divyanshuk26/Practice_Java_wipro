package Day7;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class PractoLogin {
	public static void main(String[] args)
			throws IOException, InterruptedException
	{
		Properties props = new Properties();
       FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\selenium\\demo2update.txt");
        props.load(fis);        
        String email = props.getProperty("practo.email");
        String password = props.getProperty("practo.password");
        
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));     
        driver.get("https://www.practo.com/");

        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[1]/div[1]/div[2]/div/div[3]/div[4]/span/a")).click();
        driver.findElement(By.xpath("/html/body/div[2]/div[3]/div[2]/form/div/div[1]/input")).sendKeys(email);
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
        driver.findElement(By.xpath("//*[@id=\"login\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"c-omni-container\"]/div/div[2]/div[1]/input")).sendKeys("dentist");
        driver.findElement(By.xpath("//*[@id=\"c-omni-container\"]/div/div[2]/div[2]/div[1]/div[1]/span[1]/div")).click();
        driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[4]/div/div[1]/div/div[3]/div[1]/div/div[2]/div/div/div[2]/div[1]/button")). click();
        driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[4]/div/div[1]/div/div[3]/div[2]/div/div/div/div[2]/div[2]/div/div[2]/div/span")).click();
       // driver.findElement(By.xpath("//*[@id=\"container\"]/div[2]/div/div[2]/div[2]/div/div[5]/div[3]/div[1]/button")).click();
        Thread.sleep(5000);
        
        //upload
        driver.findElement(By.xpath("//*[@id=\"container\"]/div[1]/div/div[2]/div/div[3]/div[4]/span/span[2]")).click();
        driver.findElement(By.xpath("//*[@id=\"container\"]/div[1]/div/div[2]/div/div[3]/div[4]/span/div/div[5]/a/span")).click();
        driver.findElement(By.cssSelector(".button.text-center.heading-four.btn-positive")).click();
        //popup
        //driver.findElement(By.xpath("/html/body/div[3]/div/div/div/div[1]/div")).sendKeys("C:\\Users\\ASUS\\Downloads\\image (1).png");
        //not completed
        driver.findElement(By.cssSelector("input[placeholder='Title']")).sendKeys("prescription 1");
        driver.findElement(By.xpath("/html/body/div[3]/div/div/div/div[2]/div[2]/div[2]/div/input")).click();
        driver.findElement(By.xpath("/html/body/div[4]/div/div[2]/div[2]/div[4]/div[3]")).click();
        driver.findElement(By.xpath("/html/body/div[3]/div/div/div/div[2]/div[3]/div[2]/div[2]/div")).click();
        driver.findElement(By.xpath("/html/body/div[3]/div/div/div/div[3]/div[2]")).click();

        
        Thread.sleep(5000);

//        driver.quit();
	}
}