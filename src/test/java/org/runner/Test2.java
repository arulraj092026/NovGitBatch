package org.runner;

import org.baseClass.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test2 {

	@Test(retryAnalyzer = FailureRunner.class)
	public void tc7() {
		System.out.println("Tc7");
	}
	
	@Test()
	public void tc3() {
		System.out.println("tc2");
		Assert.assertTrue(false);
	}
}



