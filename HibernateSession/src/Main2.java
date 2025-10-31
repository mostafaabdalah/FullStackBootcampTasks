import entity.Passport;
import entity.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Main2 {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate-config.xml")
                .addAnnotatedClass(Passport.class)
                .addAnnotatedClass(Person.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        try {


            session.beginTransaction();

           Person person =session.get(Person.class, 1);
            System.out.println(person);

            session.getTransaction().commit();


        }catch (Exception e) {
            e.printStackTrace();

        }
    }
}
