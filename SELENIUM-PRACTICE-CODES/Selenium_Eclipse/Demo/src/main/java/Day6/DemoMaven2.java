package Day6;

	 
	import java.time.Duration;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	 
	public class DemoMaven2 {
		    public static void main(String[] args) throws InterruptedException {
		        WebDriver driver = new ChromeDriver();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        driver.manage().window().maximize();

		        driver.get("https://360homedecor.uk/book-appointment");

		        WebElement dropdown = driver.findElement(By.xpath("//*[@id=\"choose_branch\"]"));
		        Select select = new Select(dropdown);
		        select.selectByIndex(1); 

		        WebElement dropdown2 = driver.findElement(By.xpath("//*[@id=\"choose_style\"]"));
		        Select select2 = new Select(dropdown2);
		        select2.selectByIndex(2); 
		       

		        driver.findElement(By.xpath("//input[@name='first_name' or @id='first_name']")).sendKeys("Div");
		        driver.findElement(By.xpath("//input[@name='last_name' or @id='last_name']")).sendKeys("Yan");
		        driver.findElement(By.xpath("//*[@id=\"apt_city\"]")).sendKeys("Mumbai");
		        driver.findElement(By.xpath("//*[@id=\"phone_number\"]")).sendKeys("8668729412");
		        driver.findElement(By.xpath("//input[@name='email' or @id='email']")).sendKeys("nice123@gmail.com");

		        WebElement fileInput = driver.findElement(By.xpath("//*[@id=\"layoutFiles\"]"));
		        fileInput.sendKeys("C:\\Users\\ASUS\\Downloads\\image (1).png");

		        WebElement privacyCheckbox = driver.findElement(By.xpath("//*[@id=\"privacyPolicy\"]"));
		        privacyCheckbox.click();
		         Thread.sleep(5000);
		           
		         driver.findElement(By.xpath("//*[@id=\"appointment_form\"]/div[10]/button")).click();
		           Thread.sleep(5000);
		            System.out.println("done");

		        driver.quit();
}
	}
