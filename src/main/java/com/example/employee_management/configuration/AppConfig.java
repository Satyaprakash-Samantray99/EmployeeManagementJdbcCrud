package com.example.employee_management.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = "com.example.employee_management")
@EnableTransactionManagement
public class AppConfig {

  private static final String URL =
      "jdbc:sqlserver://TNS-IT-DESKTOP\\SQLEXPRESS;" + "databaseName=Employee_data_base;"
          + "integratedSecurity=true;" + "encrypt=true;" + "trustServerCertificate=true;";

  /*
   * HikariCP DataSource Configuration
   * 
   * HikariCP is used as the database connection pool.
   * It manages and reuses database connections efficiently
   * instead of creating a new connection for every request.
   */
 
  
  @Bean
  public DataSource dataSource() {

    HikariConfig config = new HikariConfig();

    config.setJdbcUrl(URL);
    config.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

    // HikariCP settings
    config.setMaximumPoolSize(10);
    config.setMinimumIdle(5);
    config.setIdleTimeout(30000);
    config.setConnectionTimeout(20000);

    return new HikariDataSource(config);
  }
  
//JdbcTemplate bean for database operations
  @Bean
  public JdbcTemplate jdbcTemplate(DataSource dataSource) {
    return new JdbcTemplate(dataSource);
  }
  
/*
 * NamedParameterJdbcTemplate improves query readability using named parameters
 * Using named parameters instead of '?' placeholders
**/
  
  @Bean
  public NamedParameterJdbcTemplate namedParameterJdbcTemplate(DataSource dataSource) {
    return new NamedParameterJdbcTemplate(dataSource);
  }
  
/*Transaction manager handles commit and rollback of database operations
 * Ensures database operations execute as a single transaction
**/
  
  @Bean
  public PlatformTransactionManager transactionManager(DataSource dataSource) {
    return new DataSourceTransactionManager(dataSource);
  }
}
