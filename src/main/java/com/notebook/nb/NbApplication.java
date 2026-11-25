package com.notebook.nb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootApplication
public class NbApplication {
    private static final Logger log = LoggerFactory.getLogger(NbApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(NbApplication.class, args);
    }


}

