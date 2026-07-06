package com.poc.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

/**
 * Escopo Request: Uma instância por requisição HTTP.
 * * NOTA SOBRE O proxyMode: Como este bean vive menos que um Singleton, se você tentar
 * injetá-lo diretamente em um Controller (que é Singleton), o Spring quebrará no startup.
 * O 'TARGET_CLASS' cria um "proxy" (um intermediário) que busca dinamicamente a instância
 * correta da requisição HTTP atual a cada chamada de método.
 */
@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class RequestBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }

}
