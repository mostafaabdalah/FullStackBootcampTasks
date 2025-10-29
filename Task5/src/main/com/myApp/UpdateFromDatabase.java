package main.com.myApp;

import main.com.myApp.controller.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UpdateFromDatabase {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure("hibernate-config.xml")
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        session.beginTransaction();

        int id = 2;
        Student student = session.get(Student.class, id);

        System.out.println(student);


        // update

        student.setFirstName("Mostafa");
        student.setLastName("Abdallah");

        session.getTransaction().commit();
    }
}
