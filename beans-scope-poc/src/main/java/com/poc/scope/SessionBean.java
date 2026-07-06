package com.poc.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

/**
 * Escopo Session: Uma instância por sessão de usuário.
 * Útil para armazenar informações do estado do usuário atual, como carrinhos de compras
 * ou dados de autenticação da sessão. Também utiliza proxy para injeção segura.
 */
@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class SessionBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }

}
