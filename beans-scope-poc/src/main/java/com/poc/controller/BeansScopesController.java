package com.poc.controller;

import com.poc.scope.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BeansScopesController {

    private final SingletonBean singletonBean;
    private final PrototypeBean prototypeBean;
    private final RequestBean requestBean;
    private final SessionBean sessionBean;
    private final ApplicationBean applicationBean;
    private final WebSocketBean webSocketBean;

    public BeansScopesController(SingletonBean singletonBean, PrototypeBean prototypeBean,
                                 RequestBean requestBean, SessionBean sessionBean,
                                 ApplicationBean applicationBean, WebSocketBean webSocketBean) {
        this.singletonBean = singletonBean;
        this.prototypeBean = prototypeBean;
        this.requestBean = requestBean;
        this.sessionBean = sessionBean;
        this.applicationBean = applicationBean;
        this.webSocketBean = webSocketBean;
    }

    @GetMapping("/test-scopes")
    public String testScopes() {
        StringBuilder resultado = new StringBuilder();

        resultado.append("<h2>--- VALIDAÇÃO DE ESCOPOS SPRING ---</h2>");

        // 1. Singleton (Nunca muda)
        resultado.append("<p><b>Singleton Bean ID:</b> ")
                .append(singletonBean.getId())
                .append(" <i>(Será sempre o mesmo id, não importa quantas vezes atualize a página)</i></p>");

        // 2. Prototype (Muda a cada chamada ao método)
        resultado.append("<p><b>Prototype Bean ID:</b> ")
                .append(prototypeBean.getId())
                .append(" <i>(Muda a cada nova requisição pois o Spring cria uma nova instância)</i></p>");

        // 3. Request (Muda a cada F5/atualização de página)
        resultado.append("<p><b>Request Bean ID:</b> ")
                .append(requestBean.getId())
                .append(" <i>(Representa esta requisição HTTP específica. Muda a cada F5)</i></p>");

        // 4. Session (Muda apenas se você abrir em uma aba anônima ou limpar os cookies)
        resultado.append("<p><b>Session Bean ID:</b> ")
                .append(sessionBean.getId())
                .append(" <i>(Representa a sessão do seu navegador. Permanece igual no F5, mas muda se abrir em aba anônima)</i></p>");

        // 5. Application (Mesmo comportamento do Singleton no escopo interno do servidor)
        resultado.append("<p><b>Application Bean ID:</b> ")
                .append(applicationBean.getId())
                .append(" <i>(Vigora por toda a vida do ServletContext do servidor Tomcat)</i></p>");

        // 6. WebSocket (Como estamos simulando via requisição HTTP normal e usando Proxy, ele gerará um ID associado ao contexto)
        resultado.append("<p><b>WebSocket Bean ID:</b> ")
                .append(webSocketBean.getId())
                .append(" <i>(Escopo atrelado a sessões de conexões WebSocket ativas)</i></p>");

        return resultado.toString();
    }

}
