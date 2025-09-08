package Day2;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	 
	public class Demo1 {
	 
		public static void main(String[] args) throws InterruptedException
		{
	 
			        // Set ChromeDriver path
			        System.setProperty("webdriver.chrome.driver", "C:\\Users\\ASUS\\Desktop\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 
			        // Create ChromeDriver instance
			        WebDriver driver = new ChromeDriver();
	 
			        // Open Google
			        driver.get("https://www.google.com");
			        Thread.sleep(2000);
			        driver.get("https://www.selenium.dev/documentation/webdriver/getting_started/first_script/");
			        driver.get("https://www.flipkart.com/");
//			        driver.switchTo().newWindow(www.flipkart.com);
	 
			        // Print title
			      System.out.println("Page Title: " + driver.getTitle());
	 
			        // Close browser
			       // driver.quit();
			        
			        driver.close();
			    }
		}

