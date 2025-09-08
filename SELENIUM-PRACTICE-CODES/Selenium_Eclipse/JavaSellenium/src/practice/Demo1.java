package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
//	driver.navigate().to("https://www.youtube.com/");
	driver.get("https://www.youtube.com/");
}
}
