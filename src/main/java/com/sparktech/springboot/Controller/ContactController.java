//package com.sparktech.springboot.Controller;
//
//import com.sparktech.springboot.Contact;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PostMapping;
//
//
//@Slf4j
//@Controller
//public class ContactController {
//    @GetMapping("contact-us")
//    public String contactPage() {
//        return "contact";
//    }
//
//    @PostMapping("submit-form")
//    public String submitForm(@ModelAttribute Contact contact ) {
//        log.info("This is the Contact form{}", contact);
//        log.error("This is the Contact form {}", contact);
//
//        return "redirect:/contact-us";
//    }
//}
