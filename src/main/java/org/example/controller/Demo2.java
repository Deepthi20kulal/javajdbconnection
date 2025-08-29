package org.example.controller;

import org.example.dayaop.Arithmetic;
import org.example.dayaop.ArithmeticFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo2 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("container.xml");
        Holiday obj =(Holiday)context.getBean("ob2");
        obj.display();

        obj=(Holiday) context.getBean("ob3");
        obj.display();

        System.out.println("\n\nJava Container");
        context=new AnnotationConfigApplicationContext(JavaContainer.class);
        obj=(Holiday) context.getBean("f3");
        obj.display();

        obj=(Holiday) context.getBean("f4");
        obj.display();
    }



}
