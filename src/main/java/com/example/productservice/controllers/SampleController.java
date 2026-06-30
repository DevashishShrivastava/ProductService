package com.example.productservice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample") // sets base url or endpoint
public class SampleController {

    @GetMapping("/hello/{name}/{times}")
    public String getSample(@PathVariable String name, @PathVariable int times) {

        String s = "";
        for (int i = 0; i < times; i++) {
            s += "Hello " + name + "! <br>";
        }

        return s;
    }
}
