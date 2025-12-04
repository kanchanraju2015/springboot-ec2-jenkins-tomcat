package com.briz.springboot_ec2_jenkins_tomcat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class SpringbootEc2JenkinsTomcatApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootEc2JenkinsTomcatApplication.class, args);
	}
	@RequestMapping("/test")
	public String test()
	{
		return "<body bgcolor=cyan><h1><center>this is jenkins automation test</body>";
	}

}
