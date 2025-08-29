package org.example.hibernate;

import org.example.dao.StudentInterface;
import org.example.dto.studentDTO;
import org.example.ent.StudentEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.text.SimpleDateFormat;
import java.util.Date;


import java.util.List;

public class StudentDAOH {
    Configuration configuration= null;
    Session session=null;

    public StudentDAOH(){
        configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        session=configuration.buildSessionFactory().openSession();
    }


    public String addstudent(StudentEntity s) throws Exception {
        Transaction transaction=session.beginTransaction();
        StudentEntity st= new StudentEntity();
        st.setStudentid((s.getStudentid()));
        st.setFname(s.getFname());
        st.setLname(s.getLname());
        st.setDob((s.getDob()));
        session.persist(st);
        transaction.commit();
        return "added ssfly";
    }


    public String deletestudent(StudentEntity s) throws Exception {
        Transaction transaction= session.beginTransaction();
        StudentEntity entity= session.find(StudentEntity.class,s.getStudentid());
        if(entity!=null){
            session.remove(entity);
            transaction.commit();
            return "deleted";
        }
        else{
            transaction.rollback();
            return "deleted";

        }

    }


    public List<StudentEntity> getallstudents() throws Exception {
        Transaction transaction= session.beginTransaction();
        Query query= session.createQuery("from StudentEntity");
        List<StudentEntity> l1=(List<StudentEntity>) query.list();
        transaction.commit();
        return l1;
    }
}
