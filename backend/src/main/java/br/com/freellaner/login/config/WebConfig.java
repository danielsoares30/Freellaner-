package br.com.freellaner.login.config; // Ou o pacote de configuração do seu projeto

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Aplica a configuração a todos os endpoints da sua API
            .allowedOrigins("http://localhost:5174") // Permite requisições da origem do seu frontend React
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "TRACE", "CONNECT") // Permite estes métodos HTTP
            .allowedHeaders("*") // Permite todos os cabeçalhos na requisição
            .allowCredentials(true); // Permite o envio de credenciais (como cookies), se necessário
    }
}