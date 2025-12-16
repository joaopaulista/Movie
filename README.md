# 🎬 Cinema Manager REST API

Aplicação REST API desenvolvida puramente em **Java (JDK 17)** para gestão de programação de cinema.  
O projeto demonstra a aplicação prática dos **quatro pilares da POO** e **arquitetura em camadas**, **sem frameworks**.

---

## 📋 Informações Acadêmicas

- **Disciplina:** Linguagem de Programação  
- **Projeto:** API REST com Persistência e Relacionamento 1..N  
- **Linguagem:** Java 17 (OpenJDK)  
- **Banco de Dados:** H2 Database (Embedded & Persistent)  
- **Build Tool:** Maven  

---

## 🏛️ Arquitetura e Modularização

Estrutura em camadas para separação de responsabilidades:

com.projeto/
├── 🎮 controller/ # Camada de Apresentação (HttpHandler)
├── 🧠 service/ # Regras de Negócio e Validações
├── 💾 repository/ # Acesso a Dados (DAO / SQL)
├── 📦 model/ # Entidades do Domínio
├── 🔌 database/ # Configuração JDBC (Singleton)
└── 🚀 Main.java # Ponto de Entrada


---

## 🎯 Conceitos de POO Aplicados

### **1️⃣ Abstração**
Uso de classes base e interfaces para definir estruturas genéricas.  
**Ex.:** `BaseEntity`, `GenericRepository`.

### **2️⃣ Encapsulamento**
Atributos privados e controle de acesso via getters/setters.  
**Ex.:** `private String title` em *Movie*.

### **3️⃣ Herança**
Classes específicas herdando comportamentos de classes genéricas.  
**Ex.:** `Movie extends BaseEntity`.

### **4️⃣ Polimorfismo**
Interfaces com múltiplas implementações.  
**Ex.:** `GenericRepository<T>` implementado por `MovieRepository` e `SessionRepository`.

---

## 📊 Modelo de Domínio (Relacionamento 1..N)

- **Movie** → entidade principal  
- **Session** → entidade dependente  
- Regra: **Um filme pode ter várias sessões**, e **uma sessão pertence a apenas um filme**.

### Esquema SQL (H2):

```sql
CREATE TABLE session (
    ...
    movie_id BIGINT,
    FOREIGN KEY (movie_id) REFERENCES movie(id)
);
