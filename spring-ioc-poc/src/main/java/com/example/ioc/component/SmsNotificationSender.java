package com.example.ioc.component;

import org.springframework.stereotype.Component;

/**
 * Segunda implementação da interface.
 * <p>
 * Como existe mais de um Bean do tipo NotificationSender,
 * o Spring utilizará aquele marcado com @Primary.
 * <p>
 * Para testar esta implementação basta mover o @Primary
 * para esta classe.
 */

@Component
public class SmsNotificationSender implements NotificationSender {

    public SmsNotificationSender() {
        System.out.println("[Spring] Bean criado -> SmsNotificationSender");
    }

    @Override
    public void send(String destination, String message) {
        System.out.println();
        System.out.println("=========== SMS ===========");
        System.out.println("Destino : " + destination);
        System.out.println("Mensagem: " + message);
        System.out.println("===========================");
        System.out.println();
    }

}
