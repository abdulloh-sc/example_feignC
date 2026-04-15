package uz.imaan.examplee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ExampleeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExampleeApplication.class, args);
    }

}
