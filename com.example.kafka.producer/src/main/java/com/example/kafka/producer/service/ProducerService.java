package com.example.kafka.producer.service;
import com.example.kafka.producer.dto.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ProducerService {

    private  final KafkaTemplate<String,Object> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Value("${kafka.topic}")
    private  String topic;
    public ProducerService(KafkaTemplate<String, Object> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }
    public  void send(Object message){
        try {
            String jsonMessage = objectMapper.writeValueAsString(message);
            this.kafkaTemplate.send(topic, jsonMessage);
            System.out.println("message is sent to kafka:" + jsonMessage);
        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            throw new RuntimeException("JSON dönüşüm hatası", e);
        }
    }
    @PostConstruct
    public  void generateMessage(){
       /* for (int i = 0; i < 10; i++) {
            send("Mesaj deneme-1: "+i);
        }*/
        Product p = new Product(
                "Kablosuz Kulaklık",
                "Gürültü engellemeli bluetooth kulaklık",
                "Siyah",
                2499,
                true
        );
        send(p);

        Product p2 = new Product(
                "airpod",
                "Gürültü engellemeli bluetooth kulaklık",
                "mavi",
                2999,
                true
        );
        send(p2);
    }
}
