# POC - Spring Bean Scopes

POC simplificada desenvolvida em **Java 25** e **Spring Boot 3** para demonstrar na prática o comportamento, o ciclo de vida e o isolamento de instâncias dos 6 escopos de componentes (*Beans*) fornecidos pelo ecossistema Spring.

## Conceitos praticados
* **Inversão de Controle (IoC) & Injeção de Dependência:** Delegação total do ciclo de vida dos objetos ao Spring Container.
* **Component Scanning & Scoped Proxies:** Uso de proxies dinâmicos (`proxyMode = ScopedProxyMode.TARGET_CLASS`) para permitir a injeção segura de beans de ciclo de vida curto (como *Request*) dentro de beans de ciclo de vida longo (como *Singletons*).
* **Configuração Avançada de Escopos:** Registro manual e customizado de escopos complexos via `CustomScopeConfigurer`.

## Objetivos da POC
* Criar um ambiente web minimalista e isolado para testar e observar o comportamento empírico de cada escopo do Spring através de identificadores únicos (`UUID`).
* Validar as fronteiras de isolamento de memória geradas por requisições HTTP, sessões de usuário e contextos globais do servidor.

## Principais conceitos aprendidos

O Spring gerencia os beans sob 6 escopos fundamentais:

1. **Singleton (Padrão):** O Spring cria uma única instância do bean para todo o container. Todas as solicitações retornam o mesmo objeto em memória (ideal para serviços sem estado/stateless).
2. **Prototype:** Uma nova instância é criada toda vez que o bean é solicitado (via injeção ou programmaticamente). O Spring não gerencia o ciclo de vida pós-instanciação.
3. **Request:** Uma instância do bean é criada exclusivamente para cada requisição HTTP individual. O objeto é destruído assim que a requisição termina.
4. **Session:** Uma instância é vinculada à sessão HTTP do usuário. O objeto permanece ativo enquanto a sessão no navegador do usuário existir (útil para carrinhos de compras).
5. **Application:** Cria uma instância para o ciclo de vida do `ServletContext`. Embora parecido com o Singleton, o escopo de Application é compartilhado entre múltiplas aplicações Spring rodando no mesmo contexto Servlet.
6. **WebSocket:** Vincula o ciclo de vida do bean a uma sessão de conexão bidirecional ativa de WebSocket. Requer ativação explícita na infraestrutura do Spring IoC.

## Tecnologias
* **Java 25**
* **Spring Boot 3.5.16** 
* **Maven**

## Referências
* [Documentação Oficial do Spring Framework - Bean Scopes](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html)
* [Baeldung - Guide to Spring Bean Scopes](https://www.baeldung.com/spring-bean-scopes)
* [Guia de Referência do Spring Boot](https://docs.spring.io/spring-boot/index.html)