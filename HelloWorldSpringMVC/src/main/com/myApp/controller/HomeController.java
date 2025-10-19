package main.com.myApp.controller;

import main.com.myApp.dao.UserDaoImpl;
import main.com.myApp.database.DatabaseOperations;
import main.com.myApp.model.User;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;

@Controller
public class HomeController {

    private DatabaseOperations dbOperations = new DatabaseOperations();

    @RequestMapping("/")
    public String showHomePage() {
        return "formPage";
    }

    @RequestMapping("/processForm")
    public String processForm(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("email") String email,
            @RequestParam("dob") @DateTimeFormat(pattern = "yyyy-MM-dd") Date dob,
            @RequestParam("city") String city,
            Model model) {

        User user = new User(firstname, lastname, email, dob, city);

        dbOperations.connectToDatabase();

        UserDaoImpl userDao = new UserDaoImpl(dbOperations);
        userDao.save(user);

        dbOperations.disconnectFromDatabase();

        model.addAttribute("user", user);
        model.addAttribute("message", " Data submitted successfully!");

        return "resultPage";
    }
}
