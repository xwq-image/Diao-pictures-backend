package com.diao.diaopicturebacked;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("com.diao.diaopicturebacked.mapper")
public class DiaoPictureBackedApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiaoPictureBackedApplication.class, args);
    }

}
