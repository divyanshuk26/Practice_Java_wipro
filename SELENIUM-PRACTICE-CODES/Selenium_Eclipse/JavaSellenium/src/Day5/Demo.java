package Day5;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.print.PrintOptions;

import java.util.Set;
public class Demo {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	PrintOptions printOptions = new PrintOptions();
	//orientation
    printOptions.setOrientation(PrintOptions.Orientation.LANDSCAPE);
    PrintOptions.Orientation current_orientation = printOptions.getOrientation();
    System.out.println("Orientation :" + current_orientation);
    
    
}
}
