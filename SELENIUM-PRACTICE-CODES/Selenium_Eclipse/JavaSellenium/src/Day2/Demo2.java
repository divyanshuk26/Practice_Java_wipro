package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
	 
	public class Demo2 {
	 
		public static void main(String[] args){
			
			 System.setProperty("webdriver.chrome.driver", "C:\\Users\\ASUS\\Desktop\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 
			        WebDriver driver = new ChromeDriver();

			        driver.get("https://www.google.com");

			        WebElement searchBox = driver.findElement(By.name("q"));
			        searchBox.sendKeys("Selenium");
			        searchBox.submit();
			        System.out.println("Search Results Page Title: " + driver.getTitle());
			        driver.close();
			    }
		
		
			}
