package pages;

import org.openqa.selenium.WebDriver;

public class ContactUspage {

	private WebDriver driver;
	
	public void ContactUsPage(WebDriver driver) {
		this.driver = driver;
	}
	//locators
	
	
	public void navigateToContactUsPage() {
		driver.findElement().click();
		
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	
	}
	
	public boolean isPhoneNumberDisplayed() {
		return !driver.findElements(phonenum).isEmpty();
		
	}
	public boolean isAddressDisplayed() {
		return !driver.findElements(address).isEmpty();
		
	}
	public boolean isEmailDisplayed() {
		return !driver.findElements(email).isEmpty();
		
	
}
