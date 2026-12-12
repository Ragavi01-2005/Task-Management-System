package com.example.Task.Management;

import com.example.Task.Management.entity.User;
import com.example.Task.Management.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner createUsers(UserRepository userRepository) {

        return args -> {

            if (userRepository.findByUserId("Ragav").isEmpty()) {

                userRepository.save(
                        new User(
                                "Ragav",
                                "12",
                                "Ragavi",
                                "ragavi@gmail.com"
                        )
                );
            }

            if (userRepository.findByUserId("Loki").isEmpty()) {

                userRepository.save(
                        new User(
                                "Loki",
                                "34",
                                "Logeshwari",
                                "loki@gmail.com"
                        )
                );
            }

            if (userRepository.findByUserId("Ahallya").isEmpty()) {

                userRepository.save(
                        new User(
                                "Ahallya",
                                "56",
                                "Ahallyanethra",
                                "ahallya@gmail.com"
                        )
                );
            }

            if (userRepository.findByUserId("Pooja").isEmpty()) {

                userRepository.save(
                        new User(
                                "Pooja",
                                "78",
                                "Pooja",
                                "pooja@gmail.com"
                        )
                );
            }
        };
    }
}