package com.AccessFlow.access_flow;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class AccessFlowApplicationTests {

	@Test
	void contextLoads() {
	}

}
