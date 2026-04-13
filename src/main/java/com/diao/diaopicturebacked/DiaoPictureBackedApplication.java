package com.diao.diaopicturebacked;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
//获取代理对象用的
@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("com.diao.diaopicturebacked.mapper")
public class DiaoPictureBackedApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiaoPictureBackedApplication.class, args);
    }

}
