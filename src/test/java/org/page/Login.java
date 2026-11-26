package org.page;

import org.baseClass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends BaseClass{
	
	//POM 
	// POJO
	// declare the private varible 
	@FindBy(name = "name")
	private WebElement name ;
	
	@FindBy(name= "email")
	private WebElement email;
	
	@FindBy(partialLinkText = "Signup")
	private WebElement signup;
	
	// constructor 
	// stalelemnt refrence exception ignore
	public Login() {
		PageFactory.initElements(getDriver(), this);
	}
	
	// actual bussiness logic 
	
	public void login(String userName, String mail) {
		waitForElement(name).sendKeys(userName);
		waitForElement(email).sendKeys(mail);
		waitAndClick(signup);
		
	}
	

}
