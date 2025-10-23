package com.yashodhan.SpringEcom.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello_Controller {

    @GetMapping("/hello")
    public String Greeting(){
        return "Hello Spring E-com!";
    }
}
