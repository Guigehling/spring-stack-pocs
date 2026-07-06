package com.poc.scope;

import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Por padrão, se nenhuma anotação de escopo for definida, o Spring assume @Scope("singleton").
 * Isso significa que o Spring Container cria apenas UMA única instância desta classe
 * para toda a aplicação e a reutiliza em todas as injeções ou chamadas de getBean().
 */
@Component
public class SingletonBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}
