package com.deloitte.fts.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * Replaces web.xml.
 * Bootstraps Spring MVC DispatcherServlet for JakartaServlet / Tomcat10+.
 */
public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        // DB / transaction beans live in the root context
        return new Class<?>[] { DbConfig.class };
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        // MVC beans (controllers, view resolver …) live in the servlet context
        return new Class<?>[] { SpringMvcConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
}
