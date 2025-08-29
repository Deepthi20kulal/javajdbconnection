package org.example.dayaop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class JavaContainer1 {
    @Bean
    public Arithmetic A1(){
        return new Add();
    }
    @Bean
    public Arithmetic A2(){
        return new Sub();
    }
    @Bean
    public Arithmetic A3(){
        return new Mul();
    }
    @Bean
    public Arithmetic A4(){
        return new Div();
    }
    @Bean
    public Validate A5(){
        return new Validate();
    }

}
