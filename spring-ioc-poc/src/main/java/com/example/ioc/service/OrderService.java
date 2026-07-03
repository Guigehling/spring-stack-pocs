package com.example.ioc.service;

import com.example.ioc.model.Order;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável pelo fluxo de criação de pedidos.
 * <p>
 * Observe novamente que não existe:
 * <p>
 * new NotificationService(...)
 * <p>
 * O Spring fará essa criação automaticamente.
 */
@Service
public class OrderService {

    private final NotificationService notificationService;

    public OrderService(NotificationService notificationService) {
        System.out.println("[Spring] Bean criado -> OrderService");
        this.notificationService = notificationService;
    }

    public void createOrder(Order order) {
        System.out.println();
        System.out.println("================================");
        System.out.println("Criando pedido...");
        System.out.println("Pedido: " + order.getId());
        System.out.println("Cliente: " + order.getCustomer());
        System.out.println("================================");

        notificationService.sendOrderCreated(order.getEmail(), order.getId());
    }

}
