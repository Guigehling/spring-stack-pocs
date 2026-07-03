package com.example.ioc.runner;

import com.example.ioc.component.NotificationSender;
import com.example.ioc.model.Order;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import com.example.ioc.service.OrderService;

import java.util.Map;

/**
 * Classe executada automaticamente após o Spring inicializar.
 * <p>
 * Ela será utilizada para demonstrar:
 * <p>
 * - recuperação de Beans
 * - execução da aplicação
 * - inspeção do ApplicationContext
 */
@Component
public class ApplicationRunner implements CommandLineRunner {

    private final OrderService orderService;
    private final ApplicationContext context;

    public ApplicationRunner(OrderService orderService,
                             ApplicationContext context) {
        System.out.println("[Spring] Bean criado -> ApplicationRunner");

        this.orderService = orderService;
        this.context = context;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println();
        System.out.println("======================================");
        System.out.println("ApplicationContext iniciado");
        System.out.println("======================================");

        System.out.println();
        System.out.println("Bean OrderService recuperado do Container:");
        System.out.println(context.getBean(OrderService.class));

        System.out.println();
        System.out.println("Implementações encontradas para NotificationSender:");

        Map<String, NotificationSender> senders = context.getBeansOfType(NotificationSender.class);

        senders.forEach((name, bean) ->
                System.out.println(" - " + name + " -> " + bean.getClass().getSimpleName()));

        Order order = new Order(1001L, "João Silva", "joao@email.com");

        orderService.createOrder(order);

        System.out.println();
        System.out.println("Fim da aplicação.");
    }

}
