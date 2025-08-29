package org.example.dayaop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;

@Aspect
@Order(0) // for weaving
public class Validate {
        // any package, any class, any
        @Before("execution(* *.*(Double, Double))")
        public  void checknegative(JoinPoint arg) throws Exception{
            for (Object x :arg.getArgs()){
                Double y= (Double) x;
                if(y<0) throw new IllegalArgumentException("Negative value not supported");
            }
        }
        @AfterReturning(pointcut="execution(* *.*(Double, Double))",returning="result")
        public void checkvalue(Object result) throws Exception{
                Double Res= (Double)result;
             if(Res>500000) throw new IllegalArgumentException("grter than 5l");
            }
        }

