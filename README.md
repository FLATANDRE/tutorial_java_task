# Tutorial Java Task para Airflow 3.3

Este repositório é um projeto de exemplo para demonstrar como criar uma task em Java usando a nova Language Task SDK do Airflow 3.3.

Ele foi desenvolvido como base para um tutorial do canal do YouTube, com foco em mostrar como criar um bundle Java, registrar uma DAG e executar uma task conectada ao ambiente do Airflow.

> Vídeo do tutorial: https://youtu.be/OzUoqTLV4jE

## Objetivo

O objetivo desse projeto é ensinar, de forma prática, como:

- criar uma task em Java para o Airflow;
- usar a nova `Language Task SDK` do Airflow 3.3;
- registrar uma DAG com uma task customizada;
- acessar conexões do Airflow via `Client`;
- enviar dados para XCom usando `setXCom()`;
- empacotar o código em um bundle executável com Maven.

---

## Visão geral

Este exemplo utiliza:

- Java 21
- Maven
- Airflow 3.3
- `airflow-sdk` e `airflow-sdk-processor`
- `BundleBuilder` para registrar DAGs
- `Task` para implementar a lógica da task

A estrutura principal é:

- `MyBundle.java`: registra a DAG e a task
- `BucketTask.java`: contém a lógica executada pelo Airflow

---

## Estrutura do projeto

```text
tutorial_java_task/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── tutorial/
│   │               ├── BucketTask.java
│   │               └── MyBundle.java
│   └── test/
│       └── java/
│           └── com/
│               └── tutorial/
│                   └── AppTest.java
└── target/
```

---

## Como funciona

### 1. Definindo a task

A classe `BucketTask` implementa a interface `Task`:

```java
public class BucketTask implements Task {
    @Override
    public void execute(Context context, Client client) {
        var conn = client.getConnection("my_s3_bucket");

        String result = "Data fetched successfully from " + conn.host + ":" + conn.port + " with user " + conn.type;

        client.setXCom("fetch_result", result);
    }
}
```

Essa parte mostra como:

- recuperar uma conexão do Airflow usando `client.getConnection("nome_da_conexao")`;
- executar lógica de negócio em Java;
- publicar o resultado em XCom com `client.setXCom(...)`.

### 2. Registrando a DAG

A classe `MyBundle` implementa `BundleBuilder` e registra a DAG:

```java
public class MyBundle implements BundleBuilder {
    @Override
    public Iterable<Dag> getDags() {
        var dag = new Dag("my_java_dag");
        dag.addTask("fetch_data_task", BucketTask.class);
        return List.of(dag);
    }
}
```

Aqui estamos criando uma DAG chamada `my_java_dag` e adicionando uma task chamada `fetch_data_task`.

---

## Requisitos

Antes de rodar o projeto, verifique se você tem:

- Java 21 instalado
- Maven configurado
- Airflow 3.3 funcionando localmente ou em um ambiente de desenvolvimento
- acesso a uma conexão configurada no Airflow, como `my_s3_bucket`

---

## Como rodar o projeto

### Clonar o repositório

```bash
git clone https://github.com/seu-usuario/tutorial_java_task.git
cd tutorial_java_task
```

### Compilar e empacotar

```bash
mvn clean package
```

Esse comando compila o projeto, processa os metadados da SDK e gera o artefato empacotado com o plugin `maven-shade-plugin`.

---

## Configuração no Airflow

Esse exemplo assume que a conexão abaixo exista no Airflow:

```text
Connection ID: my_s3_bucket
Type: S3
Host: seu-host
Port: 443
```

O nome da conexão pode ser ajustado conforme sua necessidade. Basta alterar a linha abaixo no código:

```java
var conn = client.getConnection("my_s3_bucket");
```

---

## O que esse exemplo ensina na prática

Este projeto serve como base de estudo para entender como a nova API de tasks em Java funciona no Airflow 3.3. Você aprende:

- como criar tasks em Java;
- como registrar DAGs em código;
- como usar `Context` e `Client` da SDK;
- como interagir com conexões internas do Airflow;
- como publicar resultados para XCom;
- como empacotar sua lógica para execução como task do Airflow.

---

## Dicas para evoluir o projeto

Depois de entender esse exemplo inicial, você pode expandir o projeto para:

- ler arquivos de S3;
- processar dados em lotes;
- integrar com APIs externas;
- disparar eventos para Kafka, RabbitMQ ou outros sistemas;
- criar pipelines mais robustos com múltiplas tasks e dependências.

---

## Observações

Este repositório foi criado como exemplo didático para facilitar o aprendizado da nova `Language Task SDK` do Airflow 3.3. A ideia é mostrar a base mínima funcional para uma task Java em produção e servir de ponto de partida para projetos maiores.

---

## Autor

Projeto de exemplo para aprendizagem e tutorial no YouTube.

Se você gostou do conteúdo, deixe um like, inscreva-se e acompanhe os próximos vídeos.

---

## Links úteis

- Canal do YouTube: https://youtu.be/OzUoqTLV4jE
- Airflow 3.3
- Java 21
- Maven

---

## Licença

Este projeto é um exemplo educacional e pode ser adaptado livremente para fins de estudo e aprendizagem.
