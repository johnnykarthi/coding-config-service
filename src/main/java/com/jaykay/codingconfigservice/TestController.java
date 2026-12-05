package com.jaykay.codingconfigservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/user")
    public Map<String,String> getUser(){
        Map<String, String> user = new HashMap<>();

        user.put("name","Mani");
        user.put("age","25");
        user.put("salary","92500");
        user.put("version","v2");
        return user;
    }
}
