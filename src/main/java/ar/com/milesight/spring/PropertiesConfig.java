package ar.com.milesight.spring;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.gson.Gson;

import ar.com.algtech.commons.api.helper.ApiHelper;
import ar.com.milesight.commons.AppConfiguration;
import ar.com.milesight.commons.exceptions.BusinessException;
import ar.com.milesight.dto.InfractionCode;
import ar.com.milesight.dto.ServiceConfig;
import ar.com.milesight.dto.ServiceData;
import lombok.extern.log4j.Log4j2;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Configuration
@Log4j2
public class PropertiesConfig {
    private Gson gson = new Gson();

    @Value("#{systemProperties['PROPERTY_DIR'] ?: '/opt/APP/MILESIGHT'}")
    private String PROPERTIES_DIRECTORY;
    
    @Bean
    public ApiHelper getApiHelper() {
    	return new ApiHelper();
    }
    
    @Bean
    public AppConfiguration loadConfiguration() throws BusinessException {
        AppConfiguration configuration = AppConfiguration.getInstance();

        String pathProperties = String.format("%s/configuration.json", PROPERTIES_DIRECTORY);
        URI uri = null;
        try {
            uri = new URI("file://" + pathProperties);
        } catch (URISyntaxException e) {
            throw new BusinessException(e.getMessage());
        }
        

        try {
            String content = FileUtils.readFileToString(new File(uri), "UTF-8");
            
            if (StringUtils.isNotEmpty(content)) {
            	ServiceConfig config = gson.fromJson(content, ServiceConfig.class);
            
            	if (config!=null && !config.getServices().isEmpty()) {
            		System.out.println("");
            		System.out.println(String.format("DEVICE API: %s\n",config.getDevicesApi()));
            		
            		for (InfractionCode ic : config.getCodes()) {
            			System.out.println(String.format("IC Code: %s  Alias: %s  Filtros: %s", ic.getInfractionCode(), ic.getAlias(), ic.getFilter() ));
            		}            		
            		System.out.println("");
            		
            		for (ServiceData sd : config.getServices()) {
            			System.out.println(String.format("CONTEXT: %s ",sd.getContext()));
            			System.out.println(String.format("Base URL: %s \n",sd.getBaseUrl()));
            		}
            	}
            	
            	configuration.setConfig(config);
            }
            
        } catch (IOException e) {
            throw new BusinessException(e.getMessage());
        }

        return configuration;
    }
    
//    @Bean
//    @DependsOn(value= {"AppConfiguration.class"})
//    public ProcessorService processorService() {
//    	return new ProcessorServiceImpl();
//    }

}
