package com.poc.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Escopo WebSocket: Uma instância por sessão WebSocket ativa.
 * É utilizado principalmente em aplicações de chat em tempo real, dashboards dinâmicos
 * ou streams de dados que necessitam guardar estados específicos daquela conexão.
 */
@Component
@Scope(value = "websocket", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class WebSocketBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}
