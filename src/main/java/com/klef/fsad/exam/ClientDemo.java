package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientDemo {

    @Bean
    CommandLineRunner run(MovieRepository repo){
        return args -> {

            Movie m = new Movie(1,"RRR","2022","Released");
            repo.save(m);

            repo.updateMovie("Pushpa","Hit",1);

            System.out.println("Movie Updated Successfully");

        };
    }
}