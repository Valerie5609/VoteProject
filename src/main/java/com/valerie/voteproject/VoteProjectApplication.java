package com.valerie.voteproject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.valerie.voteproject.mapper")
public class VoteProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoteProjectApplication.class, args);
    }

}
