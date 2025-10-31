package main.com.myApp.controller;

import main.com.myApp.dao.UserDaoImpl;
import main.com.myApp.database.DatabaseOperations;
import main.com.myApp.model.User;
import main.com.myApp.model.UserDataModel;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;

@Controller
public class HomeController {

    private DatabaseOperations dbOperations = new DatabaseOperations();

    @RequestMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("userDataModel", new UserDataModel());
        return "formPage";
    }

    @RequestMapping("/processForm")
    public String processForm(@ModelAttribute("userDataModel") UserDataModel userDataModel, Model model) {




        model.addAttribute("userDataModel", userDataModel);

        return "resultPage";
    }
}
