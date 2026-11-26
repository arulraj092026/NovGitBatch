package org.runner;

import org.baseClass.BaseClass;
import org.page.Login;

public class TestSample {

	public static void main(String[] args) {
		
		BaseClass b= new BaseClass();
		b.getBrowser("chrome");
		b.launchURL("https://automationexercise.com/login");
		Login l= new Login();
		l.login("train2tech", "taron2tech@gmail.com");
	}

}
