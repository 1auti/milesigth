package ar.com.algtech.domain.spring;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.apache.commons.lang3.ClassUtils;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.cfg.Environment;
import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import ar.com.algtech.domain.commons.exceptions.BusinessException;
import lombok.extern.log4j.Log4j2;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Configuration
@EnableJpaRepositories(basePackages = {"ar.com.algtech.domain.repo", "ar.com.algtech.domain.repo.custom"}, repositoryImplementationPostfix = "CustomImpl")
@EntityScan("ar.com.algtech.domain.model")
@EnableTransactionManagement
@Log4j2
public class DatabaseConfig {


    private final static String DIALECT = "";
    private final static String HBM2DDL_AUTO = "";

    @Value("#{systemProperties['PROPERTY_DIR'] ?: '/opt/APP/DOMAINS'}")
    private String PROPERTIES_DIRECTORY;


    @Bean(name = "dataSource")
    @Primary
    public DataSource dataSource() throws BusinessException {


        Properties secureProperties = this.loadSecuredProperties();

        Properties databaseProperties = this.loadDatabaseProperties();


        String url = databaseProperties.getProperty("DB.URL");
        String user = databaseProperties.getProperty("DB.USER");
        String encryptedPassword = secureProperties.getProperty("DB.PASSWORD");
        String encryptorKey = secureProperties.getProperty("DB.PASSWORD_ENCRYPTOR");

        String password = DatabaseConfig.passwordEncryptor(encryptorKey).decrypt(encryptedPassword);

        HikariConfig config = new HikariConfig();
        config.setDriverClassName("org.postgresql.Driver");
        config.setJdbcUrl(url);
        config.setUsername(user);
        config.setPassword(password);

        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("useServerPrepStmts", "true");

        return new HikariDataSource(config);


    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean entityManagerFactoryBean = new LocalContainerEntityManagerFactoryBean();
        entityManagerFactoryBean.setDataSource(dataSource);

        String entities = "ar.com.algtech.domain.model";
        String converters = ClassUtils.getPackageName(Jsr310JpaConverters.class);
        String repos = "ar.com.algtech.domain.repo";
        entityManagerFactoryBean.setPackagesToScan(entities, converters, repos);

        entityManagerFactoryBean.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties jpaProperties = new Properties();
        jpaProperties.put(AvailableSettings.DIALECT, DIALECT);
        jpaProperties.put(AvailableSettings.HBM2DDL_AUTO, HBM2DDL_AUTO);
        jpaProperties.put(AvailableSettings.SHOW_SQL, Boolean.FALSE);
        jpaProperties.put(AvailableSettings.FORMAT_SQL, Boolean.FALSE);
        jpaProperties.put(AvailableSettings.USE_SQL_COMMENTS, Boolean.FALSE);
        entityManagerFactoryBean.setJpaProperties(jpaProperties);

        return entityManagerFactoryBean;
    }

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }


    protected static StringEncryptor passwordEncryptor(String passwordEncryptor) {
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        config.setPassword(passwordEncryptor);
        config.setAlgorithm("PBEWithMD5AndTripleDES");
        config.setKeyObtentionIterations("1000");
        config.setPoolSize("1");
        config.setProviderName("SunJCE");
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator");
        config.setStringOutputType("base64");

        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        encryptor.setConfig(config);
        return encryptor;
    }


    private Properties loadDatabaseProperties() throws BusinessException {
        Properties props = new Properties();

        String pathProperties = String.format("%s/database.properties", PROPERTIES_DIRECTORY);
        URI uri = null;
        try {
            uri = new URI("file://" + pathProperties);
        } catch (URISyntaxException e) {
            throw new BusinessException(e.getMessage());
        }

        try (FileInputStream fis = new FileInputStream(new File(uri))) {
            props.load(fis);
        } catch (IOException e) {
            throw new BusinessException(e.getMessage());
        }

        return props;
    }

    private Properties loadSecuredProperties() throws BusinessException {
        Properties props = new Properties();

        String pathProperties = String.format("%s/SECURITY/app_security.properties", PROPERTIES_DIRECTORY);
        URI uri = null;
        try {
            uri = new URI("file://" + pathProperties);
        } catch (URISyntaxException e) {
            throw new BusinessException(e.getMessage());
        }

        try (FileInputStream fis = new FileInputStream(new File(uri))) {
            props.load(fis);
        } catch (IOException e) {
            throw new BusinessException(e.getMessage());
        }

        return props;
    }

    
    public static void main(String[] args) {
        //String encriptor = "368aeb15cea98b98cbde94100215cb97";
        String encriptor = "QJb5qAA9FDUz1mnJ8iJF+tTs4sHD+xCP";
        String encriptedPass = "Dbus169NEN+nGyhh6aJawDADQqvOnxuy";

        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        config.setPassword(encriptor);
        config.setAlgorithm("PBEWithMD5AndTripleDES");
        //config.setAlgorithm("PBEWithMD5AndDES");
        config.setKeyObtentionIterations("1000");
        config.setPoolSize("1");
        config.setProviderName("SunJCE");
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator");
        config.setStringOutputType("base64");

        encryptor.setConfig(config);
        encryptor.setPassword(encriptor);
        
        boolean doEncrypt = true;
        
        if (!doEncrypt) {
	       String decript = encryptor.decrypt(encriptedPass);
	        log.info("Clave sin encriptar: {}", decript);
        } else {
	        String encripted = encryptor.encrypt("Z4zUbkYA");
	        log.info("Clave encriptada: {}", encripted);
        }
    }
    
}
