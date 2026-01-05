package com.JunitPracticeDemo.Practice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PracticeTest {
	
	Practice practice = new Practice();

	@Test
	void testCheckFirst2CharatersAreA_withInputAs_AABD() {
		assertEquals("BD",practice.checkFirst2CharatersAreA("AABD") );
	}
	@Test
	void testCheckFirst2CharatersAreA_withInputAs_AAAA() {
		assertEquals("AA",practice.checkFirst2CharatersAreA("AAAA") );
	}
	@Test
	void testCheckFirst2CharatersAreA_withInputAs_AABDOI() {
		assertEquals("BDOI",practice.checkFirst2CharatersAreA("AABDOI") );
	}
	
	@Test
	void testCheckFirstAndLastCharsAreSame_withInputAs_SUGBSUI() {
		assertFalse(practice.checkFirstAndLastCharsAreSame("SUGBSUI"));
	}
	@Test
	void testCheckFirstAndLastCharsAreSame_withInputAs_SUSUSUSUI() {
		assertFalse(practice.checkFirstAndLastCharsAreSame("SUSUSUSUI"));
	}
	@Test
	void testCheckFirstAndLastCharsAreSame_withInputAs_SGUGBSUSG() {
		assertTrue(practice.checkFirstAndLastCharsAreSame("SGUGBSUSG"));
	}
	
	

}
