package com.unla.Fitba;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;
import com.unla.Fitba.config.JwtConfig;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
@EnableConfigurationProperties(JwtConfig.class)
@EnableScheduling
public class FitbaApplication {

    @Value("${frontUrl}")
    private String frontUrl;

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure().directory("..").filename(".env").load();

        System.setProperty("MYSQL_HOST", dotenv.get("MYSQL_HOST"));
        System.setProperty("MYSQLDB_LOCAL_PORT", dotenv.get("MYSQLDB_LOCAL_PORT"));
        System.setProperty("MYSQLDB_DATABASE", dotenv.get("MYSQLDB_DATABASE"));
        System.setProperty("MYSQLDB_USER", dotenv.get("MYSQLDB_USER"));
        System.setProperty("MYSQLDB_ROOT_PASSWORD_LOCAL", dotenv.get("MYSQLDB_ROOT_PASSWORD_LOCAL"));
        System.setProperty("JWT_EXPIRATION", dotenv.get("JWT_EXPIRATION"));
        System.setProperty("JWT_SECRET", dotenv.get("JWT_SECRET"));
        System.setProperty("FRONT_URL", dotenv.get("FRONT_URL"));
        System.setProperty("MIN_SEG_API_URL", dotenv.get("MIN_SEG_API_URL"));
        System.setProperty("MIN_SEG_SYSTEM_ID", dotenv.get("MIN_SEG_SYSTEM_ID"));
        System.setProperty("MIN_SEG_PASSWORD", dotenv.get("MIN_SEG_PASSWORD"));
        System.setProperty("CRON_JOB", dotenv.get("CRON_JOB"));

        SpringApplication.run(FitbaApplication.class, args);
    }

    @Bean
    public WebMvcConfigurer corsConfigurer()
    {
        return new WebMvcConfigurer()
        {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins(frontUrl)
                        .allowedMethods("*")
                        .allowedHeaders("*");
            }
        };
    }
}
