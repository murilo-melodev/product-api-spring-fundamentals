# product-api-spring-fundamentals

## Sobre o projeto

API REST de cadastro de produtos construída com Spring Boot.
Projeto de estudo focado em consolidar fundamentos reais, 
não apenas fazer funcionar, mas entender cada camada.

---

## Por que esse projeto existe

Esse projeto não foi feito para impressionar. Foi feito
para consolidar.

Estou em transição de carreira para desenvolvimento backend
Java, estudando de forma autodidata e progressiva. Cada projeto
tem um objetivo específico — esse foi entender como o Spring Boot
funciona na prática, criar uma API REST do zero e testá-la
com o Postman.

Queria entender o papel real de cada camada: o que o Controller
faz, o que o Repository faz, como o Service conecta os dois —
e principalmente, como o Spring gerencia isso sem que eu precise
criar nada na mão.

---

## O que foi novo nesse projeto

Nos meus projetos anteriores em Java puro eu controlava tudo,
criava os objetos com new, chamava as camadas diretamente no Main,
exibia dados no console. Funcionava, mas eu era responsável
por cada conexão.

Nesse projeto a lógica mudou. O Spring assume o controle.
Você declara o que sua classe precisa, anota corretamente,
e ele injeta os objetos automaticamente.

Isso tem um nome: Inversão de Controle com Injeção de Dependência.

No início parece mágica. Depois que você entende, parece óbvio.
Essa transição de mentalidade foi a parte mais importante
desse projeto.

---

## O que foi mais difícil

Entender os fundamentos de uma API REST, o protocolo HTTP,
os tipos de requisição, o que significa buscar um recurso pelo
ID via URL, e como testar tudo no Postman.

Não é que seja complicado. É diferente. No console você vê
tudo acontecendo na frente. Na API você manda uma requisição
e espera a resposta.

Depois que fiz o primeiro POST e vi o JSON retornando com o
UUID gerado automaticamente, a ficha caiu.

---

## Arquitetura
```
com.murilo.product_api
├── model         → a entidade — define o que é um produto
├── repository    → armazena e recupera dados
├── service       → as regras de negócio
└── controller    → porta de entrada — recebe requisições HTTP
```

Cada camada tem uma responsabilidade única e não ultrapassa ela.
O Controller não tem lógica. O Service não conhece HTTP.
O Repository não decide nada — só persiste.

---

## Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | `/products` | Lista todos os produtos |
| POST | `/products` | Cria um novo produto |
| GET | `/products/{id}` | Busca produto por ID |

---

## Exemplo de uso

Criar produto:
```json
POST /products
{
    "name": "Shampoo",
    "price": 25.90
}
```

Resposta:
```json
{
    "id": "0b7ffee4-0327-4d6c-8b42-2e64a5e93a52",
    "name": "Shampoo",
    "price": 25.9
}
```

---

## Stack

- Java 21
- Spring Boot 4.0.5
- Spring Web
- Spring Boot DevTools
- Maven
- Dados em memória — sem banco de dados ainda

---

## O que vem a seguir

Esse projeto é o ponto de partida de uma progressão deliberada.

Os próximos projetos vão integrar Java puro, MVC, SRP,
Spring Boot e API REST com banco de dados real (PostgreSQL)
e Spring Data JPA. Depois disso, segurança: autenticação JWT
e autorização por roles.

Objetivo de longo prazo: backend Java com perfil de mercado
brasileiro — Java, Spring Boot e AWS.

---

## Sobre o estudo

Estudo de forma autodidata, construindo projeto a projeto.
Cada repositório aqui documenta essa evolução — do Java puro
ao Spring Boot, um conceito de cada vez.

---

## Autor

Murilo Vinicius Alves Melo

GitHub: github.com/murilo-melodev

LinkedIn: www.linkedin.com/in/murilovinicius-devmelo