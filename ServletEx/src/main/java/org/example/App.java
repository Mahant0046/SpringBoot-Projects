package org.example;


import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import javax.servlet.Servlet;

public class App
{
    public static void main( String[] args ) throws LifecycleException {
        Tomcat tomcat=new Tomcat();

        Context context=tomcat.addContext("",null);
        Tomcat.addServlet(context,"HelloServlet",  new HelloServlet());
        context.addServletMappingDecoded("/Hello","HelloServlet");

        tomcat.start();
        tomcat.getServer().await();

    }
}
