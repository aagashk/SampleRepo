package org.test.junitt;

import org.junit.Assert;
import org.junit.Test;

public class B {
	@Test
	public void test() {
		Assert.assertFalse("Verify B2", false);
		System.out.println("Test");
	}
	@Test
	public void test1() {
		Assert.assertTrue("Verify B1", true);
		System.out.println("Test1");
	}
	@Test
	public void test2() {
	
		System.out.println("Test2");
	}
	@Test
	public void test3() {
	
		System.out.println("Test3");
	}
	

}
