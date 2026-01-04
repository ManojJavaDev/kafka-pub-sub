package com.Kafka_pub_sub.Kafka_pub_sub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaPubSubApplication {

	public static void main(String[] args) {

		SpringApplication.run(KafkaPubSubApplication.class, args);
		System.out.println("Kafka Pub Sub Application Started");
	}

}
