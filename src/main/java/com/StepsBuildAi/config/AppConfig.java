package com.StepsBuildAi.config;


import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class AppConfig {

    private final Dotenv dotenv = Dotenv.load();

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(dotenv.get("DB_DRIVER"));
        dataSource.setUrl(dotenv.get("DB_URL"));
        dataSource.setUsername(dotenv.get("DB_USERNAME"));
        dataSource.setPassword(dotenv.get("DB_PASSWORD"));
        return dataSource;
    }

    @Bean
    public String openAiApiKey() {
        return dotenv.get("OPENAI_API_KEY");
    }

    @Bean
    public String openAiModel() {
        return dotenv.get("OPENAI_MODEL");
    }

    @Bean
    public String openAiMethodology() {
        return dotenv.get("OPENAI_METHODOLOGY");
    }
}
