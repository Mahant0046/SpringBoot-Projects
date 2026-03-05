package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Developer dev=context.getBean(Developer.class);
        dev.coding();

        // Xml based configuration
//        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
//
//        Devloper dev=(Devloper) context.getBean(Devloper.class);
//        dev.coding();
//
//        Devloper dev2=(Devloper) context.getBean(Devloper.class);
//        dev2.coding();


    }
}
