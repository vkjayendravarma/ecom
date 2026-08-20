package com.ecom.payment;

import com.ecom.common.config.KafkaConsumerConfig;
import com.ecom.common.config.KafkaProducerConfig;
import com.ecom.common.config.MapperConfig;
import com.ecom.common.exceptions.GlobalExceptionHandler;
import com.ecom.common.model.KafkaMessage;
import com.ecom.common.util.KafkaProduceMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.sql.DataSource;

@SpringBootApplication
@CrossOrigin(origins = "*", allowedHeaders = "*")
@Import({GlobalExceptionHandler.class, MapperConfig.class,
		KafkaConsumerConfig.class,
		KafkaProducerConfig.class,
		KafkaProduceMessage.class,
		KafkaMessage.class})
public class PaymentApplication {

	private  final DataSource dataSource;

	public PaymentApplication(DataSource dataSource) {
		this.dataSource = dataSource;
	}


	public static void main(String[] args) {
		SpringApplication.run(PaymentApplication.class, args);
	}

}
