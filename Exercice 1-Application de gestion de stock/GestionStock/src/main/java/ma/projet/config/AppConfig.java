package ma.projet.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Configuration Class
 * Enables component scanning for @Service annotated classes
 */
@Configuration
@ComponentScan(basePackages = {"ma.projet.service", "ma.projet.dao"})
public class AppConfig {
    // Spring will automatically detect and register beans with @Service annotation
}
