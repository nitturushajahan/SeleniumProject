package StepDefinations;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.Cucumeber.PageObjects.LoginPO;
import com.cucumebr.BaseTest.BaseTest;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageStep extends BaseTest
{
	LoginPO loginpo;
	
	public LoginPageStep() throws IOException {
		super();
	}

	@After
	public void teardown() {
		driver.close();
	}
	
	
	@Given("^user Launch the Home page$")
	public void user_launch_the_home_page() throws IOException {
		inilisebrowser();
		String applicationUrl=  prop.getProperty("URL");
		 	
		driver.get(applicationUrl);
		loginpo= new LoginPO();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginpo.cookieHandle();
		loginpo.clickoncreateAccount();
		
		loginpo.ExistingUserLogin();
	    
	}
	
	

	@Then ("^user enter the \"(.*)\" and \"(.*)\"$")
	public void userdetails(String username, String password) {
		
		
	}
	
	
	@Then("user enter the last name")
	public void user_enter_the_last_name() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("submit the form page")
	public void submit_the_form_page() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("verify the homepage title")
	public void verify_the_homepage_title() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}




}
