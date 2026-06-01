package de.eisner.qrcodeservicespringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the Spring Boot QR Code Service application.
 */
@SpringBootApplication
public class QrcodeServiceSpringBootApplication {

    /**
     * Main method to start the Spring application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(QrcodeServiceSpringBootApplication.class, args);
    }

}
