package com.poc;

import com.poc.scope.PrototypeBean;
import com.poc.scope.SingletonBean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BeansScopesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeansScopesApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext context) {
        return args -> {
            System.out.println("\n--- INÍCIO DA VALIDAÇÃO DOS ESCOPOS ---");

            // ==========================================
            // 1. TESTANDO O ESCOPO SINGLETON
            // ==========================================
            System.out.println("\n>> Solicitando SingletonBean duas vezes ao container:");
            SingletonBean singletonBean01 = context.getBean(SingletonBean.class);
            SingletonBean singletonBean02 = context.getBean(SingletonBean.class);

            System.out.println("Instância 1 ID: " + singletonBean01.getId());
            System.out.println("Instância 2 ID: " + singletonBean02.getId());

            // Como é Singleton, ambas as variáveis apontam para o mesmo endereço de memória.
            // O operador '==' vai validar a identidade das referências (deve ser true).
            System.out.println("São exatamente a mesma instância? " + (singletonBean01 == singletonBean02));

            // ==========================================
            // 2. TESTANDO O ESCOPO PROTOTYPE
            // ==========================================
            System.out.println("\n>> Solicitando PrototypeBean duas vezes ao container:");
            PrototypeBean prototypeBean01 = context.getBean(PrototypeBean.class);
            PrototypeBean prototypeBean02 = context.getBean(PrototypeBean.class);

            System.out.println("Instância 1 ID: " + prototypeBean01.getId());
            System.out.println("Instância 2 ID: " + prototypeBean02.getId());

            // Como é Prototype, o Spring criou objetos distintos em memória para p1 e p2.
            // O operador '==' deve retornar false, e os IDs gerados serão diferentes.
            System.out.println("São exatamente a mesma instância? " + (prototypeBean01 == prototypeBean02));

            System.out.println("\n--- FIM DA VALIDAÇÃO ---");
        };
    }

}
