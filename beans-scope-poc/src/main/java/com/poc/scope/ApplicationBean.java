package com.poc.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

/**
 * Escopo Application: Uma instância por ServletContext.
 * Usado para armazenar atributos ou configurações globais da aplicação web.
 */
@Component
@Scope(value = WebApplicationContext.SCOPE_APPLICATION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class ApplicationBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }

}
