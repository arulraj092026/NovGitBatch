package org.runner;

import org.baseClass.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Test1 {
	
	@Test
	public void tc1() {
		System.out.println("tc2");

	}
	@Test
	public void tc2() {
		System.out.println("tc3");
	}
	@Test
	public void tc3() {

		System.out.println("tc5");
	}
	@Test(dependsOnMethods = {"tc1"})
	public void t4() {
		System.out.println("tc1");
	}
}
