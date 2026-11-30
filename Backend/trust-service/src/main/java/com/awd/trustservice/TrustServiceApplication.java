package com.awd.trustservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TrustServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrustServiceApplication.class, args);
	}

}
