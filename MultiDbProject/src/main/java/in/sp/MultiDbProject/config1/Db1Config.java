package in.sp.MultiDbProject.config1;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@EnableTransactionManagement
public class Db1Config {
	
	@ConfigurationProperties(prefix="db1.datasource")
	
    public DataSource db1DataSource() {
        return DataSourceBuilder.create().build();
    }

	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory( EntityManagerFactoryBuilder emfb) {
	    HashMap<String, Object> properties = new HashMap<>();
	    properties.put("hibernate.hbm2ddl-auto", "update");
	    properties.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
	    properties.put("hibernate.show-sql", "true");
	    properties.put("hibernate.format_sql", "true");

	    return emfb.dataSource(db1DataSource())
	               .packages("com.telusko.MultiDbProject.model.customer")
	               .properties(properties)
	               .persistenceUnit("telusko_db")
	               .build();
	@Bean
	public PlatformTransactionManager db1TransctionManager(@Qualifier("db1EntityManger") EntityManagerFactory factory) {
		return new JpaTransactionManager(factory);
	}
	
	
	
	} 

}
