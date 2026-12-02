package com.ex;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OApplicationTests {

	@Test
	void contextLoads() {
	}


	@Test
	void sum(int a, int b){

		System.out.println(a+b);
	}
}
