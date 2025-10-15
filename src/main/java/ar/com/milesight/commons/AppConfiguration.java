/**
 * 
 */
package ar.com.milesight.commons;

import org.springframework.stereotype.Component;

import ar.com.milesight.dto.ServiceConfig;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Component
public class AppConfiguration {
	private static AppConfiguration ourInstance;
	@Getter @Setter
	private ServiceConfig config;
	
	public AppConfiguration() {
	}
	
	public static AppConfiguration getInstance() {
		if (ourInstance==null) {
			ourInstance=new AppConfiguration();
		}				
		return ourInstance;
	}
}
