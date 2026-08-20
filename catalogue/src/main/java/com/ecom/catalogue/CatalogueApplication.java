package com.ecom.catalogue;

import com.ecom.common.config.MapperConfig;
import com.ecom.common.exceptions.GlobalExceptionHandler;
import com.ecom.common.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.sql.DataSource;

@SpringBootApplication
@CrossOrigin(origins = "*", allowedHeaders = "*")
@Import({GlobalExceptionHandler.class, MapperConfig.class})
public class CatalogueApplication {
	private  final DataSource dataSource;

	public CatalogueApplication(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		SpringApplication.run(CatalogueApplication.class, args);
	}

}
