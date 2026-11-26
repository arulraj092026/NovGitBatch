package org.runner;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class FailureAll implements IAnnotationTransformer {

	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {

		  Class<? extends IRetryAnalyzer> r = annotation.getRetryAnalyzerClass();
		if (r == null) {
			annotation.setRetryAnalyzer(FailureRunner.class);
		}
	}

}
