package org.example.controller;

import org.example.dayaop.Arithmetic;
import org.example.dayaop.ArithmeticFactory;

public class DemoArithmeticFactory {
        public static void main(String[] args) {
            try{
                Arithmetic ob= ArithmeticFactory.getArithmaeticfactory("1");
                System.out.println(ob.calc(50000d,20d));


            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

    }

