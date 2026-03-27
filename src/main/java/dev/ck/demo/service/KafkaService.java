package dev.ck.demo.service;

import dev.ck.demo.domain.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KafkaService {
    private String message = "";
    private List<String> processIds = new ArrayList<>();

    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;

    public String sendMessage(Course course) {
        kafkaTemplate.send("cktest", course);
        return "***Course message sent to kafka server";
    }

    @KafkaListener(topics="cktest", groupId="courseConsumerGroup1")
    public void consume(Course course) {
        message = "***Got the data from kafka" + course;
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }
}
