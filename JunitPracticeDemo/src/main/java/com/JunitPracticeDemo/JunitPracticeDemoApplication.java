package com.JunitPracticeDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.JunitPracticeDemo.Practice.Practice;

@SpringBootApplication
public class JunitPracticeDemoApplication{

	public static void main(String[] args) {
		SpringApplication.run(JunitPracticeDemoApplication.class, args);
//		Practice practice = new Practice();
//		practice.checkFirstAndLastCharsAreSame("S");
	}
	

}
