package ar.com.algtech.domain.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
//ver solo con ar.com.algtech.domain
@ComponentScan(basePackages="ar.com.algtech.domain")
@EnableMongoRepositories("ar.com.algtech.domain.dao")
public class DomainsApplication {

	public static void main(String[] args) {
		SpringApplication.run(DomainsApplication.class, args);
	}
}
