package net.tinvention.training.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import net.tinvention.training.service.AbstractService;

/**
 * it is only for main application
 *
 * @author stefano.campanini@tinvention.net
 *
 */
@Configuration
@PropertySource("classpath:/application.properties")
@ComponentScan(basePackageClasses = { AbstractService.class })
public class AppConfig {

}
