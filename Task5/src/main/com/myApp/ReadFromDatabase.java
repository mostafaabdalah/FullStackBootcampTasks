package main.com.myApp;

import main.com.myApp.model.Product;
import main.com.myApp.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ReadFromDatabase {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure("hibernate-config.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        session.beginTransaction();
        Query<Product> query = session.createQuery("from Product ", Product.class);


        List<Product> products = query.getResultList();


        for (Product p : products) {
            System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice());
        }
        //commit the changes
        session.getTransaction().commit();


       // Query<Double> query = session.createQuery("select sum(price) from Product");

      //  Double totalPrice = query.getSingleResult();
       // System.out.println(totalPrice);
        }
}
