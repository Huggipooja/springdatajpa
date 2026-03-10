package com.ErrorHandling.ErrorHandling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Scanner;

@SpringBootApplication
public class ErrorHandlingApplication {

	public static void main(String[] args) {

		//configuring tomcat server by code
		HashMap serverConf=new HashMap();
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the port number");
		int port = scan.nextInt();
		serverConf.put("server.port", port);
		serverConf.put("spring.applicationn.name", "ErrorHandling");
		serverConf.put("spring.profiles.active", "Development");
https://marketplace.eclipse.org/metrics/successful_installs/last30days

		SpringApplication sprapp = new SpringApplication(ErrorHandlingApplication.class);
	    sprapp.run(args);


	}
https://marketplace.eclipse.org/metrics/successful_installs/last30days
}https://marketplace.eclipse.org/metrics/successful_installs/last30days
