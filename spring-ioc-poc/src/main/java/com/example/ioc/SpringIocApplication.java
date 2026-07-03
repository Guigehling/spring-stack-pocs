package com.example.ioc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação.
 * <p>
 * O método SpringApplication.run() é responsável por:
 * <p>
 * 1. Criar o ApplicationContext (Container IoC)
 * 2. Executar o Component Scan
 * 3. Encontrar todas as classes anotadas com:
 * - @Component
 * - @Service
 * - @Repository
 * - @Controller
 * - @Configuration
 * 4. Criar os Beans
 * 5. Resolver as dependências
 * 6. Injetar os Beans automaticamente
 * 7. Executar todos os CommandLineRunner encontrados
 */
@SpringBootApplication
public class SpringIocApplication {

    public static void main(String[] args) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("      Spring Core - IoC POC");
        System.out.println("======================================");
        System.out.println();

        SpringApplication.run(SpringIocApplication.class, args);
    }


}
