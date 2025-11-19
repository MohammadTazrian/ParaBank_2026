package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pagefactory.MasterPageFactory;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef {
	WebDriver driver;
	MasterPageFactory mpf;
	
	
	@Given("Open the browser")
	public void open_the_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	   
	}

	@Given("pass the Parabank URL {string}")
	public void pass_the_parabank_url(String URL) {
	    driver.navigate().to(URL);
	}

	@When("Enter the username {string}")
	public void enter_the_username(String username) {
	    mpf = new MasterPageFactory(driver);
		mpf.getUsername().sendKeys(username);
	}

	@When("Enter the password {string}")
	public void enter_the_password(String password) {
	    mpf.getPassword().sendKeys(password);
	}

	@When("click on Login button")
	public void click_on_login_button() {
	    mpf.getLoginbtn().click();
	}

	@Then("validate Login is successful")
	public void validate_login_is_successful() {
	    
		Boolean status = mpf.getLogoutbtn().isDisplayed();
		System.out.println("Log out button there or not = " + status);

	}

	@Given("Quit all browser")
	public void quit_all_browser() {
	    
		driver.quit();
	}

}
