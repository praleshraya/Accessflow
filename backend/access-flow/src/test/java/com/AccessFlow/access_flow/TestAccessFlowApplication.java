package com.AccessFlow.access_flow;

import org.springframework.boot.SpringApplication;

public class TestAccessFlowApplication {

	public static void main(String[] args) {
		SpringApplication.from(AccessFlowApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
