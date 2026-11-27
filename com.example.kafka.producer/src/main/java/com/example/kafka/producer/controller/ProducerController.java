package com.example.kafka.producer.controller;
import com.example.kafka.producer.dto.Product;
import com.example.kafka.producer.service.ProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;




@RestController // <-- @Controller yerine @RestController kullanıldı
@RequestMapping("producer")
public class ProducerController {

    @Autowired
    private ProducerService producerService;

    @GetMapping("/health")
    public String healthCheck(@RequestBody String message) {
        producerService.send(message);
        return "Message is sent Successfully";
    }
    @PostMapping
    public Product sendProductMessage(@RequestBody Product message) {
    producerService.send(message);
    return  message;
    }
}