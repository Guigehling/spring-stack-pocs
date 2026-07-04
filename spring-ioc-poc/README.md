# Spring Core - IoC (Inversion of Control)

## Conceitos praticados

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring IoC Container
- Beans
- ApplicationContext
- Component Scan
- Constructor Injection
- Uso das anotações `@Component`, `@Service` e `@Primary`
- Múltiplas implementações de uma mesma interface

---

## Objetivos da POC

- Compreender o funcionamento do Container IoC do Spring.
- Demonstrar como o Spring cria e gerencia Beans automaticamente.
- Aplicar Injeção de Dependências utilizando construtores.
- Comparar a criação manual de objetos com o gerenciamento realizado pelo Spring.
- Demonstrar como trocar implementações sem alterar as classes consumidoras.

---

## Principais conceitos aprendidos

- O Spring é responsável pela criação e gerenciamento dos objetos da aplicação (Beans).
- A Injeção de Dependências reduz o acoplamento entre as classes.
- O `ApplicationContext` é o Container IoC responsável por criar, armazenar e fornecer os Beans.
- O uso de interfaces permite substituir implementações facilmente.
- O `@Primary` define qual implementação será utilizada quando existirem múltiplos Beans compatíveis.
- A Injeção por construtor é a abordagem recomendada pelo Spring para resolução de dependências.

---

## Tecnologias

- Java 25
- Spring Boot 3.5.x
- Maven

---

## Referências

- Spring Framework - Core Technologies  
  https://docs.spring.io/spring-framework/reference/core.html

- Spring Framework - The IoC Container  
  https://docs.spring.io/spring-framework/reference/core/beans.html

- Spring Framework Reference Documentation  
  https://docs.spring.io/spring-framework/docs/current/reference/html/core.html