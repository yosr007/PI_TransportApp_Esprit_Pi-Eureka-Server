package tn.youssef.pieurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class PiEurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PiEurekaServerApplication.class, args);
    }

}
