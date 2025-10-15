/**
 * @autor Ing. Diego G. Farias
 */
package ar.com.milesight.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import ar.com.milesight.commons.AppConfiguration;
import ar.com.milesight.services.ProcessorService;

/**
 * @autor Ing. Diego G. Farias
 */

@Component
public class CustomHealthIndicator implements HealthIndicator {
	@Autowired
	private ProcessorService dispositivoService;
	
	private AppConfiguration serviceConfig = AppConfiguration.getInstance();

	
	@Override
	public Health health() {		
        boolean isHealthy = checkMyServiceStatus(); 
        if (isHealthy) {
            return Health.up().withDetail("MILESIGHT Service", "operational").build();
        } else {
            return Health.down().withDetail("MILESIGHT Service", "unavailable").build();
        }
	}
	
    private boolean checkMyServiceStatus() {
        return true; // Or false based on actual status
    }
}
