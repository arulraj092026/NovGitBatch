package org.runner;

import org.baseClass.BaseClass;
import org.junit.runner.RunWith;
import org.page.LoginPage;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;




@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/featurefile", glue = "org.stepdefinition", dryRun = false, monochrome = true, plugin = {"pretty",
		"json:target\\jsonreport.json",
        "html:target/cucumber-reports.html"})
public class TestRunner {
	

}
