package net.atos.alif;

//import net.atos.alif.services.impl.FactureGeneratorNumberServiceImp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//import org.springframework.cloud.openfeign.EnableFeignClients;


@ComponentScan
@EnableScheduling
@EnableFeignClients
@EnableEurekaClient
@SpringBootApplication
public class AlifFacturationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlifFacturationsApplication.class, args);
    }

	/*@Bean
	public FactureGeneratorNumberServiceImp factureGeneratorNumberServiceImp() {
		return new FactureGeneratorNumberServiceImp();
	}*/

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("http://localhost:4200");
            }
        };
    }

}
