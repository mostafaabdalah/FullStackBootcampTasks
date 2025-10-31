package main.com.myApp;

import main.com.myApp.model.Product;
import main.com.myApp.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class CreateInstructorAndCourse {

    public static void main(String[] args) {


    // define the Session factory
    SessionFactory sessionFactory = new Configuration()
            .configure("hibernate-config.xml")
            .addAnnotatedClass(Product.class)
            .addAnnotatedClass(User.class)
            .buildSessionFactory();

    //define session
    Session session = sessionFactory.getCurrentSession();

        try {


        //open the transaction
        session.beginTransaction();


            Product product = new Product(
                    "iPhone 16",
                    "Latest Apple smartphone",
                    55000.0,
                    10,
                    "Apple",
                    new Date()
            );

            session.save(product);
            session.getTransaction().commit();

        }catch (Exception exception)
    {
        exception.printStackTrace();
    }finally {
        session.close();
    }

}
}
