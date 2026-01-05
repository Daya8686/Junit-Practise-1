package com.JunitPracticeDemo.Practice;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Test;



class PracticingArrayTest {

	@Test
	void testArrayEqualsAfterSort() {
		
		int arr[]= {32,54,76,67,8,3};
		int expectedArr[]= {3,8,32,54,67,76};
		Arrays.sort(arr);
		assertArrayEquals(expectedArr, arr);
		
	}
	
	@Test
	void testArrayForNullArray() {	
		int arr[]= null;
		assertThrows(NullPointerException.class, ()->Arrays.sort(arr));	
	}
	
	@Test
	void testPerfomenceWithArraySort() {
		
		long startTime=System.nanoTime();
		int arr[]= {24,56,53,8};
		for(int i=1;i<=1000000;i++) {
			arr[0]=i*2;
			Arrays.sort(arr);
		}
		long endTime=System.nanoTime();
		long duration=endTime-startTime;
		
		assertTrue(duration<100_000_000,"Perfomace issue in sorting");
	}
	


}
