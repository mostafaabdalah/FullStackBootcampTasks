package main.com.myApp;

import main.com.myApp.controller.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class CreateInstructorAndCourse {

    public static void main(String[] args) {


    // define the Session factory
    SessionFactory sessionFactory = new Configuration()
            .configure("hibernate-config.xml")
            .addAnnotatedClass(Student.class)
            .buildSessionFactory();

    //define session
    Session session = sessionFactory.getCurrentSession();

        try {

            Student student = new Student("John", "Smith");
        //open the transaction
        session.beginTransaction();

        //retrieve object from database


            session.save(student);
        //commit the changes
        session.getTransaction().commit();
    }catch (Exception exception)
    {
        exception.printStackTrace();
    }finally {
        session.close();
    }

}
}
