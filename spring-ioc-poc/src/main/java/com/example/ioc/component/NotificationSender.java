package com.example.ioc.component;

/**
 * Interface utilizada pelo NotificationService.
 * <p>
 * Observe que o serviço depende da interface,
 * e não de uma implementação específica.
 * <p>
 * Isso reduz o acoplamento da aplicação.
 */
public interface NotificationSender {

    void send(String destination, String message);

}
