package com.abhi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.abhi.service.ArithmeticOperations;

public class ArithmeticOperationsTest 
{
	@Test
	public void testSumWithPositives()
	{
		ArithmeticOperations ops=new ArithmeticOperations();
		double a=100.0;
		double b=200.0;
		double excepted=300;
		double actual = ops.sum(a, b);
		assertEquals(excepted, actual);
		
	}
	
	@Test
	public void testSumWithNegatives()
	{
		ArithmeticOperations ops=new ArithmeticOperations();
		double a=-100.0;
		double b=-200.0;
		double excepted=-300;
		double actual = ops.sum(a, b);
		assertEquals(excepted, actual);
	}
	
	@Test
	public void testSumWithMixedvalues()
	{
		ArithmeticOperations ops=new ArithmeticOperations();
		double a=-100.0;
		double b=200.0;
		double excepted=100.0;
		double actual = ops.sum(a, b);
		assertEquals(excepted, actual);
	}
	
	@Test
	public void testSumWithZeroValues()
	{
		ArithmeticOperations ops=new ArithmeticOperations();
		double a=0.0;
		double b=0.0;
		double excepted=0.0;
		double actual = ops.sum(a, b);
		assertEquals(excepted, actual);
		
	}
	
	@Test
	@Disabled
	public void testSumWithHighValues()
	{
		ArithmeticOperations ops=new ArithmeticOperations();
		double a=111111111.0;
		double b=222222222.0;
		double excepted=333333332.0;
		double actual = ops.sum(a, b);
		assertEquals(excepted, actual,0.5,"testing With High Values is failed");
		
	}
}
