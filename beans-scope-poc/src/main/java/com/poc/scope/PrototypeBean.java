package com.poc.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * A anotação @Scope("prototype") altera o comportamento padrão do Spring.
 * Com ela, o Spring NÃO reutiliza instâncias. Toda vez que o container receber uma
 * requisição para este Bean (seja via @Autowired ou context.getBean()), ele usará o
 * operador 'new' nos bastidores para devolver uma instância completamente nova.
 */
@Component
@Scope("prototype")
public class PrototypeBean {

    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}
