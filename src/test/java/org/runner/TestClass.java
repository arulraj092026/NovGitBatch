package org.runner;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class TestClass {
// Parameter
//	@Parameters({ "email", "password" })
//	@Test
//	public void tc1(String uname, String pass) {
//		System.out.println("UserName " + uname);
//		System.out.println(" password" + pass);
//	}

	@Test(groups = "smoke")
	public void tc1() {
		System.out.println("tc1");
	}

	@Test(groups = "smoke")
	public void tc2() {
		System.out.println("tc2");
		System.out.println("tc3");
	}

	@Test(groups = "sanity")
	public void tc3() {
		System.out.println("tc4");
	}

	@Test(groups = "sanity")
	public void tc4() {
		System.out.println("tc5");
	}

	@Test(groups = "reg")
	public void tc5() {
		System.out.println("tc6");
		System.out.println("tc7");
	}

	@Test(groups = "reg")
	public void tc6() {
		System.out.println("tc8");
	}

}
