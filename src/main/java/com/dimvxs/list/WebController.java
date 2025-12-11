package com.dimvxs.list;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "index"; // вернёт templates/index.html
    }

    @GetMapping("/registration")
    public String registration() {
        return "registration"; // вернёт templates/registration.html
    }

    @GetMapping("/authorization")
    public String authorization() {
        return "authorization"; // вернёт templates/authorization.html
    }
    

}
