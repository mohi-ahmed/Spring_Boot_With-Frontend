//package com.sparktech.springboot.Controller;
//
//import com.sparktech.springboot.Registration;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PostMapping;
//
//@Slf4j
//@Controller
//public class RegistrationController {
//    @GetMapping("reg-go")
//    public String registration() {
//        return "registration";
//    }
//
//    @PostMapping("submit-reg")
//    public String registrationFor(@ModelAttribute Registration registration) {
//        log.info("this is the registration form{}",registration);
//        log.error("This is the registration form error{}",registration);
//        return "redirect:/reg-go";
//    }
//}
