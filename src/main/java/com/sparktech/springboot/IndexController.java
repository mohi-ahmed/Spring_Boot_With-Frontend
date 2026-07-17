package com.sparktech.springboot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Slf4j
@Controller
public class IndexController {

    @GetMapping("/")
    public String indexPage()  {
        return "index";
    }

    @GetMapping("contact-us")
    public String contactPage() {
        return "contact";
    }

    @PostMapping("submit-form")
    public String submitForm(@ModelAttribute Contact contact ) {
        log.info("This is the Contact form{}", contact);
        log.error("This is the Contact form {}", contact);

        return "redirect:/contact-us";
    }


    @GetMapping("reg-go")
    public String registration() {
        return "registration";
    }

    @PostMapping("submit-reg")
    public String registrationFor(@ModelAttribute Registration registration) {
        log.info("this is the registration form{}",registration);
        log.error("This is the registration form error{}",registration);
        return "redirect:/reg-go";
    }

}

