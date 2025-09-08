package steps;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.ContactUspage;

public class ContactUsSteps {

		private WebDriver driver;
		private ContactUspage contactUsPage;
		
		@Given("Given I am ont he Contact us page")
		public void i_am_on_hte_contact_us_page() {
			driver = DriverFactory.getDriver();
			contactUsPage = new ContactUspage(driver);
			contactUsPage.navigateToContactUsPage();
		}
		@Then("the page title should be \"Contact Us\"")
		public void the_page_title_should_be(String expectedTitle) {
			String actualTitle = contactUsPage.getPageTitle();
			Assert.assertEquals(actualTitle, expectedTitle, "Page title is not matched");
		}
		@Then ("the phone number should be displayed ")
		public void the_phone_number_should_be_displayed() {
			Assert.assertTrue(contactUsPage.isPhoneNumberDisplayed(), "phone number not displayed");
			
		}
		@Then("the address should be displayed ")
		public void the_address_should_be_displayed() {
			Assert.assertTrue(contactUsPage.isAddressDisplayed(), "address is not displayed");
		}
		
		@Then ("And the email should be displayed")
		public void the_email_should_be_displayed() {
			Assert.assertTrue(contactUsPage.isEmailDisplayed(), "email is not displayed");
		}
		
}
