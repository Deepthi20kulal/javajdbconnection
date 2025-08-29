package org.example.dayaop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;

@Aspect
@Order(1)
public class ValidateTwo {
    @Before("execution(* *.*(Double, Double))")
    public  void checknegative(JoinPoint arg) throws Exception{
        for (Object x :arg.getArgs()){
            Double y= (Double) x;
            if(y>30000d) throw new IllegalArgumentException("invalid value grtr than 2l");
        }
    }
}
