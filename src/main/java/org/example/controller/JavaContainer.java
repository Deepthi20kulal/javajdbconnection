package org.example.controller;

import org.example.dayaop.Arithmetic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.example.dao.studentDAO;

@Configuration

public class JavaContainer {
    @Bean
    public studentDAO f1(){
        return new studentDAO();

    }
    @Bean
    public studentDAO f2() {
        return new studentDAO();
    }


    @Bean
    public Holiday f3() {
        return new Holiday("Gandhi jayanthi", "2 October");

    }



    @Bean
    public Holiday f4(){
        Holiday ob= new Holiday();
        ob.setHolidayName("Lab Bahadur shashtri Janam Divas");
        ob.setHolidayDate("2 October");
        return ob;

    }


}
