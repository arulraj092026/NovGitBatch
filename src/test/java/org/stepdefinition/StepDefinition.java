package org.stepdefinition;

import org.baseClass.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {
	
//	BaseClass b = new BaseClass();
//	@Given("usre should open the application")
//	public void usre_should_open_the_application() {
//	  
//		
//		b.getBrowser(Proberties.Chrome);
//		b.launchURL(Proberties.url);
//	}
//	@When("user should enter the {string} and {string}")
//	public void user_should_enter_the_and(String string, String string2) {
//	   System.out.println(string);
//	   System.out.println(string2);
//	   
//	}
//	@Then("verifiying the home page")
//	public void verifiying_the_home_page() {
//	    System.out.println("Then");
//	}
//
	
	
	@Given("User should open the facebook application")
	public void user_should_open_the_facebook_application() {
		
		System.out.println("given");
	}
	@When("User enters the username and password in the application")
	public void user_enters_the_username_and_password_in_the_application() {
		System.out.println("when");
	    
	}
	@When("User clicks the login button")
	public void user_clicks_the_login_button() {
		System.out.println("when");
	}
	@Then("User verifies the application moved to home page")
	public void user_verifies_the_application_moved_to_home_page() {
		System.out.println("Then");
	}
	
	@Given("usre should open the application")
	public void usre_should_open_the_application() {
	    System.out.println("given");
	}
	@When("user should enter the {string} and {string}")
	public void user_should_enter_the_and(String userName, String password) {
		System.out.println(userName);
		System.out.println(password);
	}
	@Then("verifiying the home page")
	public void verifiying_the_home_page() {
	    System.out.println("Then");
	}


}
