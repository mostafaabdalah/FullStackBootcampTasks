package main.com.myApp;

import main.com.myApp.model.Product;
import main.com.myApp.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UpdateFromDatabase {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure("hibernate-config.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        session.beginTransaction();

        // define the query
        Query query = session.createQuery("update Product set name=:n where id=:i");

        // set the parameters
        query.setParameter("n", "Samsung Mobil s25");
        query.setParameter("i", 2);
        //execute the query
        int status = query.executeUpdate();
        System.out.println(status);



        session.getTransaction().commit();
        session.close();

    }
}
