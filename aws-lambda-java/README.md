# ☕ Lambda Java — Saudação

Função AWS Lambda **muito simples** escrita em Java.  
Acedes no browser → a Lambda devolve uma página HTML com saudação personalizada.

---

## 📁 Estrutura do Projeto

```
aws-lambda-java/
├── pom.xml                                    ← dependências Maven
├── README.md                                  ← este ficheiro
└── src/main/java/com/exemplo/lambda/
    └── SaudacaoHandler.java                   ← o código Java (ÚNICO ficheiro!)
```

---

## 🔧 Pré-requisitos

1. **Java 21** — `java -version` (instala de adoptium.net)
2. **Maven** — `mvn -version` (instala de maven.apache.org)
3. **Conta AWS** — com acesso à consola (console.aws.amazon.com)

---

## 🚀 Passo a Passo para Deploy

### 1. Compilar e empacotar

```bash
cd aws-lambda-java
mvn clean package
```

Isto cria o ficheiro: `target/lambda-saudacao-1.0.jar`

### 2. Criar a Lambda na AWS

1. Vai a **console.aws.amazon.com** → **Lambda** → **Create function**
2. Escolhe:
   - **Function name:** `saudacao-java`
   - **Runtime:** `Java 21`
   - **Architecture:** `x86_64`
3. Clica **Create function**

### 3. Fazer upload do JAR

1. Na página da função, secção **Code source**
2. Clica **Upload from** → **.zip or .jar file**
3. Seleciona o ficheiro `target/lambda-saudacao-1.0.jar`
4. Clica **Save**

### 4. Configurar o Handler

Na secção **Runtime settings** → **Edit**:

```
Handler: com.exemplo.lambda.SaudacaoHandler::handleRequest
```

### 5. Criar o URL público (Function URL)

1. Vai ao separador **Configuration** → **Function URL**
2. Clica **Create function URL**
3. **Auth type:** `NONE` (para acesso público — só para teste!)
4. Clica **Save**
5. Copia o URL gerado (algo como: `https://abc123.lambda-url.eu-west-1.on.aws/`)

### 6. Testar no browser!

```
https://abc123.lambda-url.eu-west-1.on.aws/
https://abc123.lambda-url.eu-west-1.on.aws/?nome=Ana
https://abc123.lambda-url.eu-west-1.on.aws/?nome=Pedro
```

---

## 📖 Conceitos Java Praticados

| Conceito               | Onde no código                              |
|------------------------|---------------------------------------------|
| Classes e métodos      | `SaudacaoHandler`, todos os métodos         |
| Interface (implements) | `implements RequestHandler<...>`            |
| Generics (`<T, R>`)    | `RequestHandler<Request, Response>`         |
| Tipos primitivos (int) | `int hora = ...`                            |
| if / else if / else    | `obterSaudacao()`                           |
| Map (coleção)          | `getQueryStringParameters()`, headers       |
| String formatting      | `String.formatted()`, text blocks           |
| Null safety            | verificação `if (params != null)`           |
| Constantes (final)     | `FORMATO_PT`                                |
| LocalDateTime          | `LocalDateTime.now()`                       |
| Annotations (@Override)| no método `handleRequest`                   |

---

## 💡 Ideias para Expandir

Depois de teres isto a funcionar, experimenta:

1. **Adicionar um parâmetro `lang`** → saudação em inglês ou português
2. **Calcular algo** → `?a=10&b=5&op=somar` → mini-calculadora
3. **Devolver JSON** em vez de HTML (muda Content-Type para `application/json`)
4. **Ligar a DynamoDB** → guardar e ler dados de uma base de dados
