package ar.com.milesight.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//ver solo con ar.com.algtech.domain
@ComponentScan(basePackages="ar.com.milesight")
public class MileSightApplication {

	public static void main(String[] args) {
		SpringApplication.run(MileSightApplication.class, args);
	}
}
