# agenda-java-web

Guia rápido de como compilar e executar este projeto em sua máquina local.

## Requisitos

* **Java (JDK) 1.8++**
* **Apache Maven**

(Não é necessário instalar o Tomcat, pois o Maven já baixa e executa o servidor automaticamente.)

## Como executar

1. Abra seu terminal ou prompt de comando
2. Navegue até a pasta raiz deste projeto
3. Execute o comando Maven:

   ```bash
    mvn clean package tomcat7:run
    ```
4. Aguarde o Maven baixar as dependências (na primeira vez) e iniciar o servidor.

Quando o servidor estiver rodando, acesse a aplicação no seu navegador:
**[http://localhost:8080/demo](http://localhost:8080/demo)**
   
