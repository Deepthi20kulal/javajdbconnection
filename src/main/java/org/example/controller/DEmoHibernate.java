package org.example.controller;



import org.example.ent.StudentEntity;
import org.example.hibernate.StudentDAOH;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class DEmoHibernate {
    public static void main(String[] args) {
        try{
//            System.out.println("we are in hibernate");
           StudentDAOH obj= new StudentDAOH();
//            List<StudentEntity> st = obj.getallstudents();
//            st.forEach(System.out::println);

            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                obj.addstudent(new StudentEntity(3010, "anish", "bhattaa", sdf.parse("2004-04-27")));
            } catch (ParseException e) {
                e.printStackTrace(); // Or handle it more gracefully
            }

        }catch(Exception e){
        System.out.println(e.getMessage());
        }
    }
}
