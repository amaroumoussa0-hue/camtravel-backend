package com.camtravel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync; // Import nécessaire pour l'asynchronisme

@SpringBootApplication
@EnableAsync // Active l'exécution des méthodes @Async en arrière-plan
public class CamtravelApplication {

    public static void main(String[] args) {
        SpringApplication.run(CamtravelApplication.class, args);
    }
}
