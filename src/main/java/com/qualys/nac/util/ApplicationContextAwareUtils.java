package com.qualys.nac.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class ApplicationContextAwareUtils implements ApplicationContextAware {
	private static ApplicationContext context;

    public void setApplicationContext(ApplicationContext context) throws BeansException {
    	ApplicationContextAwareUtils.context = context;
    }

    public static ApplicationContext getApplicationContext() {
        return context;
    }

    public static Object getBean(Class serviceName) {
        return context.getBean(serviceName);
    }

    public static Object getBean(String beanName) {
        return context.getBean(beanName);
    }

    public static ObjectMapper getObjectMapper() {
        return context.getBean(ObjectMapper.class);
    }
}
