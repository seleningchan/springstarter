package com.example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {
    private HelloProperties helloProperties;
    public IndexController(HelloProperties properties){
        this.helloProperties = properties;
    }
    @RequestMapping("/")
    public String index(){
        return this.helloProperties.getName() +"欢迎您";
    }
}
