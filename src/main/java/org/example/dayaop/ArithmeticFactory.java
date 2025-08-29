package org.example.dayaop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ArithmeticFactory {
    public  static  Arithmetic getArithmaeticfactory(String ch){
         ApplicationContext context =new AnnotationConfigApplicationContext(JavaContainer1.class);
         Arithmetic obj =(Arithmetic) context.getBean("A"+ch);
         return obj;
    }
}
