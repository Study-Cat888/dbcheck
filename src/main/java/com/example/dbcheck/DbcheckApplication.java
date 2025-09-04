package com.example.dbcheck;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class DbcheckApplication {

    public static void main(String[] args) {
        SpringApplication.run(DbcheckApplication.class, args);
    }

    @Bean
    CommandLineRunner testDb(JdbcTemplate jdbc) {
        return args -> {
            Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
            String version = jdbc.queryForObject("SELECT VERSION()", String.class);
            String now = jdbc.queryForObject("SELECT NOW()", String.class);

            System.out.println("=== MySQL 联合测试 ===");
            System.out.println("SELECT 1 -> " + one);
            System.out.println("MySQL VERSION() -> " + version);
            System.out.println("NOW() -> " + now);
            System.out.println("数据库连接正常 ✅");
        };
    }
}

