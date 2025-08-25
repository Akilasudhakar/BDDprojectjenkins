package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AddtoCartPage;
import pages.CheckoutPage;
import pages.CustomerInformationPage;
import pages.LoginPage;
import pages.LogoutPage;
import pages.OverviewPage;
import pages.SelectProductPage;
import pages.ValidationPage;
import utils.ExcelReader;

public class PlaceOrderStepDef {
	LoginPage loginPage;
	SelectProductPage selectProductPage;
	AddtoCartPage addtoCartPage;
	CheckoutPage checkoutPage;
	CustomerInformationPage customerInformationPage;
	OverviewPage overViewPage;
	LogoutPage logOutPage;
	WebDriver driver = Hooks.driver;
	ExtentTest extTest = Hooks.extTest;
	ValidationPage validationPage ;
	
	static String[][] excelData;
	
	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() {
		
		String expResult = "https://www.saucedemo.com/";
		String actResult = driver.getCurrentUrl();
		Assert.assertEquals(actResult,expResult);
		
		if(excelData == null) {
			excelData = ExcelReader.readData();
		}
		
	    
	}
	@When("the user enter username as {string} and password as {string} and click login buttton")
	public void the_user_enter_username_as_and_password_as_and_click_login_buttton(String username, String password) {
		
		loginPage = new LoginPage(driver,extTest);
		int row = Hooks.currentRow;
		username = excelData[row][0];
		password = excelData[row][1];
		boolean actResult = loginPage.validateLogin(username, password);
		Assert.assertTrue(actResult);
	   
	}
	@When("the user selects the product")
	public void the_user_selects_the_product() {
		selectProductPage = new SelectProductPage(driver,extTest);
		boolean actResult = selectProductPage.selectProduct();
		Assert.assertTrue(actResult);
	    
	}
	@When("the user clicks on Add to Cart button")
	public void the_user_clicks_on_add_to_cart_button() {
		addtoCartPage = new AddtoCartPage(driver,extTest);
		boolean actResult = addtoCartPage.addToCart();
		Assert.assertTrue(actResult);
		
		
	    
	}
	@When("the user clicks on the Cart icon")
	public void the_user_clicks_on_the_cart_icon() {
		boolean actResult = addtoCartPage.clickCartIcon();
		Assert.assertTrue(actResult);
	}
	@When("the user clicks on the Checkout button")
	public void the_user_clicks_on_the_checkout_button() {
		checkoutPage = new CheckoutPage (driver,extTest);
		boolean actResult = checkoutPage.clickCheckout();
		Assert.assertTrue(actResult);
	    
	    
	}
	@When("the user enters customer information enter firstname as {string} and lastname as {string} and zipcode as {string} and click continue button")
	public void the_user_enters_customer_information_enter_firstname_as_and_lastname_as_and_zipcode_as_and_click_continue_button(String fName, String lName, String zcode) {
		customerInformationPage = new CustomerInformationPage(driver,extTest);
		int row = Hooks.currentRow;
		fName = excelData[row][2];
		lName = excelData[row][3];
		zcode = excelData[row][4];
		boolean actResult = customerInformationPage.addCustomerDetails(fName,lName,zcode);
		Assert.assertTrue(actResult);
	    
	    
	}
	@When("the user verifies the product and click Finish button")
	public void the_user_verifies_the_product_and_click_finish_button() {
		overViewPage = new OverviewPage(driver,extTest);
		boolean actResult = overViewPage.clickFinish();
		Assert.assertTrue(actResult);
	    
	}
	@When("the user clicks the logout button")
	public void the_user_clicks_the_logout_button() {

		logOutPage = new LogoutPage(driver,extTest);
		boolean actResult = logOutPage.logout();
		Assert.assertTrue(actResult);
		
	    
	}
	@Then("the user validates the login button in the login page")
	public void the_user_validates_the_login_button_in_the_login_page() {
		
		validationPage = new ValidationPage(driver,extTest);
		boolean actResult = validationPage.validatepage();
		Assert.assertTrue(actResult);
		
	    
	}


}
