package com.ecom.cart;

import com.ecom.common.config.KafkaProducerConfig;
import com.ecom.common.config.MapperConfig;
import com.ecom.common.exceptions.GlobalExceptionHandler;
import com.ecom.common.util.KafkaProduceMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.sql.DataSource;

@SpringBootApplication
@CrossOrigin(origins = "*", allowedHeaders = "*")
@Import({GlobalExceptionHandler.class, MapperConfig.class, KafkaProducerConfig.class, KafkaProduceMessage.class})
public class CartApplication {
	private  final DataSource dataSource;

    public CartApplication(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    public static void main(String[] args) {
		SpringApplication.run(CartApplication.class, args);
	}

}
