package org.example.controller;

import org.example.dao.DbConnect;
import org.example.dao.StudentInterface;
import org.example.dao.studentDAO;
import org.example.dto.studentDTO;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.Connection;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        try{


            //xml
            //Connection co= DbConnect.getConnection();
            //System.out.println("Connection established");
            //doa
            //ApplicationContext context=new ClassPathXmlApplicationContext("container.xml");//ioc  , object is not created , taken from the container
           // StudentInterface ob= new studentDAO();
            //add data
          //  StudentInterface ob= (StudentInterface)context.getBean("ob1") ;


            //java
            ApplicationContext context=new AnnotationConfigApplicationContext(JavaContainer.class);
            //StudentInterface ob= (StudentInterface)context.getBean(studentDAO.class) ;
            StudentInterface ob= (StudentInterface)context.getBean("f1") ;

            String message = ob.addstudent(new studentDTO("3003","Bhushan3","Kumar","2001-10-12"));
            System.out.println(message);

            //getdata

            //List<studentDTO> l1 =ob.getallstudents();
            //l1.forEach(System.out::println);

           // String message = ob.deletestudent(new studentDTO("3001","","",""));
           // System.out.println(message);



        }catch (Exception e){
            System.out.println("Error: "+e.getMessage() );
        }
    }
}
