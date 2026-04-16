package org.example.bai02_ss09.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

public class homeController {
    @Controller
    public class HomePageController {

        @GetMapping("/home")
        public String homePage(
                @CookieValue(value = "guest_name", defaultValue = "Khach la") String guestName,
                Model model) {

            if ("Khach la".equals(guestName)) {
                model.addAttribute("msg", "Chao khach la!");
            } else {
                model.addAttribute("msg", "Chao mung " + guestName + " tro lai");
            }

            return "home-page";
        }
    }
}
