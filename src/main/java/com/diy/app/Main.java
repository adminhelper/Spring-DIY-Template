package com.diy.app;

import com.diy.app.servlet.HomeServlet;
import com.diy.app.servlet.LecturesServlet;
import com.diy.framework.web.server.TomcatWebServer;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.security.CodeSource;

public class Main {
    public static void main(String[] args) {
        final Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);

        try {
            tomcat.start();
            final Thread awaitThread = new Thread(() -> tomcat.getServer().await());

//            final Context context = tomcat.addContext("", new File(".").getAbsolutePath());
            final Context context = tomcat.addWebapp("", new File("src/main/resources").getAbsolutePath());
            Tomcat.addServlet(context, "homeServlet", new HomeServlet());
            Tomcat.addServlet(context, "lecturesServlet", new LecturesServlet());

            context.addServletMappingDecoded("/home", "homeServlet");
            context.addServletMappingDecoded("/lectures/*", "lecturesServlet");

            awaitThread.start();
        } catch (LifecycleException e) {
            throw new RuntimeException(e);
        }
    }
}