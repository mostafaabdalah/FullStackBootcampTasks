package main.com.myApp.controller;

import main.com.myApp.database.DatabaseOperations;
import main.com.myApp.model.UserDataModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;

@Controller
public class HomeController {

    @Autowired
    private DatabaseOperations dbOperations;

    @RequestMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("userDataModel", new UserDataModel());
        return "formPage";
    }

    @RequestMapping("/processForm")
    public String processForm(@Valid @ModelAttribute("userDataModel") UserDataModel userDataModel, BindingResult bindingResult, Model model) {


        if (bindingResult.hasErrors()) {
            return "formPage";
        }

        if (!userDataModel.getPassword().equals(userDataModel.getConfirmPassword())) {
            model.addAttribute("passwordError", "Passwords do not match");
            return "formPage";
        }

        dbOperations.insertUser(userDataModel);


        model.addAttribute("userDataModel", userDataModel);

        return "resultPage";
    }
}
