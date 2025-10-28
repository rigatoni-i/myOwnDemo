package com.mydemo.myOwnDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyOwnDemoApplication {

	public static void main(String[] args) {

        SpringApplication.run(MyOwnDemoApplication.class, args);
        System.out.println("Hello, My Own Demo!");

        TaskRepo taskrepo = null; // Placeholder for actual TaskRepo instance

        WebContoller webContoller = new WebContoller(taskrepo);
        System.out.println(webContoller.itWorks());
	}

}
