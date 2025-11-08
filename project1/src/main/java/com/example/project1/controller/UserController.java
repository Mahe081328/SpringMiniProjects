package com.example.project1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.example.project1.model.ClientData;
import com.example.project1.model.ReviewData;
import com.example.project1.service.ClientService;
import com.example.project1.service.ReviewService;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class UserController {

    @Autowired
    private ClientService cr;
    @Autowired
    private ReviewService rr;

    @GetMapping("/about")
    public String aboutPage() {
        return "about";
    }
    
    @GetMapping("/home")
    public String homePage(){
        return "home";
    }

    @GetMapping("/review")
    public String reviewsPage(Model md){
        md.addAttribute("reviewData", new ReviewData());
        return "reviews";
    }


    @PostMapping("/thankyoupage")
    public String postMethodName(@ModelAttribute("reviewData") ReviewData rd){
        rd.setRevDate(new java.sql.Date(System.currentTimeMillis()));
        rr.save(rd);
        return "thankyoupage";
    }

    @GetMapping("/register")
    public String regPage(Model md) {
        md.addAttribute("clientData", new ClientData());
        return "form";
    }    

    @PostMapping("/thankyou")
    public String addClient(@ModelAttribute("clientData") ClientData cd) {
        cr.save(cd);
        return "thankyou";
    }
}
