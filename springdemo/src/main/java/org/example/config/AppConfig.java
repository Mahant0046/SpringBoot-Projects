package org.example.config;

import org.example.Computer;
import org.example.Desktop;
import org.example.Developer;
import org.example.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
@Bean
public Developer developer(@Autowired Computer laptop){
    return  new Developer();
}

@Bean
public Laptop laptop(){
        return  new Laptop();
}

@Bean
public Desktop desktop(){
        return new Desktop();
}
}
