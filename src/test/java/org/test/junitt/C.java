package org.test.junitt;

import org.junit.Assert;
import org.junit.Test;

public class C {
	@Test
	public void test() {
		Assert.assertTrue("Verify B2", true);
		System.out.println("Test");
	}
	@Test
	public void test1() {
		//Assert.assertFalse("Verify A1" , false);
		System.out.println("Test1");
	}
	@Test
	public void test2() {
	
		System.out.println("Test2");
	}
	@Test
	public void test3() {
		Assert.assertTrue("Verify A1", true);
	
		System.out.println("Test3");
	}
	

}
