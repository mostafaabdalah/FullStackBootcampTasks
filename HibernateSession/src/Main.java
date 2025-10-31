import entity.Passport;
import entity.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate-config.xml")
                .addAnnotatedClass(Passport.class)
                .addAnnotatedClass(Person.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        try {


            session.beginTransaction();

           Person person =new Person("ahmed", "salah", new Date());

            Passport passport = new Passport(person, "abc123");
            session.save(passport);

            session.getTransaction().commit();

        }catch (Exception e) {
            e.printStackTrace();

        }
    }
}
