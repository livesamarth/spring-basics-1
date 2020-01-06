package com.springL2;

import java.io.File;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

public class App 
{
    public static void main( String[] args )
    {
    	Resource r = new FileSystemResource(new File("src/main/java/com/springL2/beans.xml"));
    	BeanFactory b = new XmlBeanFactory(r);
    	Movie m = (Movie) b.getBean("movie");
    	System.out.println(m);
    }
}
