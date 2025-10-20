package org.example.springjdbc.springdatajdbc;

import org.example.springjdbc.jdbc01.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Optional;

@SpringBootApplication
public class MainApplication {
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(UserRepository repository) {
        return args -> {
            // repository.save(new User("kim", "kim@kim.com"));
            User user = repository.findById(1L).get();
            System.out.println(user);


            System.out.println("=========== findByaName ============");
            User userKang = repository.findByName("kang");
            System.out.println(userKang);


            System.out.println("=========== findByEmail ============");
            User userCarami = repository.findByEmail("carami@carami.com").orElse(null);
            System.out.println(userCarami);


            System.out.println("=========== abcUser ============");
            repository.abcUser("aa@aa.com");

        };

    }
}
