package main.com.myApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.Period;

@Controller
public class HomeController
{

    @RequestMapping("/")
    public String showHomePage()
    {

        return "/WEB-INF/viewu/formPage.jsp";
    }

    @RequestMapping("/processForm")
    public String processForm(HttpServletRequest request , Model model)
    {
        //step1: get name from request


        int year = Integer.parseInt(request.getParameter("year"));
        int month = Integer.parseInt(request.getParameter("month"));
        int day = Integer.parseInt(request.getParameter("day"));

        LocalDate userDOB = LocalDate.of(year, month, day);
        LocalDate today = LocalDate.now();

        Period period = Period.between(userDOB, today);


        //step2: add name to model
        model.addAttribute("year" , period.getYears());
        model.addAttribute("month" , period.getMonths());
        model.addAttribute("day" , period.getDays());


        //step3: return view page
        return "/WEB-INF/viewu/resultPage.jsp";
    }
}


