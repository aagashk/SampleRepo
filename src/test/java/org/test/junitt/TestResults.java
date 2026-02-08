package org.test.junitt;

import java.util.Iterator;
import java.util.List;

import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestResults {
	
	@Test
	public void Results() {
		Result rc = JUnitCore.runClasses(B.class, A.class, C.class);
		System.out.println("Total Run Count...." + rc.getRunCount());
		System.out.println("Total fail Count...." + rc.getFailureCount());
		System.out.println("Total ignore Count...." + rc.getIgnoreCount());
		System.out.println(rc.getRunTime());
		
		System.out.println("Suite status............"+ rc.wasSuccessful());
		
		//Failures
		List<Failure> failures = rc.getFailures();
		System.out.println("Failure parts");
		
		for (Failure failure : failures) {
			System.out.println(failure);
			System.out.println(failure.getTestHeader());
			System.out.println(failure.getMessage());
			System.out.println(failure.getException());
			System.out.println("=======================");

			
		}
			
		}
		
		
		
	}


