package com.ecom.catalogue.controller;

import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.exceptions.httpExceptions.BadRequestException;
import com.ecom.common.exceptions.httpExceptions.InternalServerException;
import com.ecom.common.util.HttpResponseHandler;
import org.apache.logging.log4j.util.InternalException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;

@RestController
@RequestMapping("/api/health")
public class HealthCheck {

    private final DataSource dataSource;

    public HealthCheck(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    @GetMapping("/db")
    public ResponseEntity<JsonHttpResponse> heathCheck() {

        // check DB

        final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
        try {
            restTemplate.execute("select 1");
        } catch (DataAccessException e) {
            throw new InternalServerException("Unable to connect DB");
        }



//        throw  new BadRequestException("Bad");
        return HttpResponseHandler.success("OK");
    }
}
