package dev.ck.demo.controller;

import dev.ck.demo.domain.Course;
import dev.ck.demo.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class DemoController {

    @Autowired
    private KafkaService kafkaService;

    @GetMapping("/test")
    public String demo() {
        System.out.println("In /test!!!");
        return "demo test";
    }

    @PostMapping("/addcourse")
    public String addCourse(@RequestBody Course course) {
        String resp = kafkaService.sendMessage(course);
        System.out.println(resp);
        return resp;
    }

    @GetMapping("/getlastfetchedcourse")
    public String getCourse() {
        return kafkaService.getMessage();
    }
}
