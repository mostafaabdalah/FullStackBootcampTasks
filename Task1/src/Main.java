import com.vehiclesSystem.model.Car;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.vehiclesSystem.model");

        Car c1 = context.getBean( Car.class);
        Car c2 = context.getBean( Car.class);


        c1.setModel("aaa");
        c1.setBrand("BMW");
        c1.setPrice(30000);

        c1.setModel("ddd");
        c1.setBrand("Volvo");
        c1.setPrice(20000);

        System.out.println("c1: " + c1);
        System.out.println("c2: " + c2);

        context.close();


    }
}
