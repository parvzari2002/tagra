package com.example.tagra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TagraApplication implements CommandLineRunner {

	@Autowired
	@Qualifier("smsNotification")
	private SendNotification smsService;

	@Autowired
	@Qualifier("emailNotification")
	private SendNotification emailService;

	public static void main(String[] args) {
		SpringApplication.run(TagraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		smsService.sendNotification("Sms....");
		emailService.sendNotification("email...");
	}
}