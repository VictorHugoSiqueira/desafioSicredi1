# 🚀 Automação de Testes de API - Sicredi

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![RestAssured](https://img.shields.io/badge/RestAssured-5.3.0-blue)
![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-yellow)
![Coverage](https://img.shields.io/badge/Coverage-6%20endpoints-green)

Framework de automação de testes de API desenvolvido para validação de endpoints REST utilizando Java, RestAssured e TestNG. 
**Atualizado com cobertura completa de endpoints e descobertas de inconsistências na API**.

## 📊 Cobertura Atual de Testes

### **✅ Endpoints Testados (6 endpoints)**

| Categoria | Endpoint | Método | Cenários Testados | Status |
|-----------|----------|--------|-------------------|--------|
| **Autenticação** | `/auth/login` | POST | Credenciais válidas, inválidas, vazias, JSON malformado | ✅ |
| **Autenticação** | `/auth/products` | GET | Token válido, token inválido, sem token, token expirado | ✅ |
| **Produtos** | `/products` | GET | Listar todos, paginação (skip/limit), estrutura resposta | ✅ |
| **Produtos** | `/products/{id}` | GET | ID existente, ID inexistente (404), ID negativo | ✅ |
| **Produtos** | `/products/add` | POST | Dados completos, dados mínimos, preços negativos, validações | ✅ |
| **Usuários** | `/users` | GET | Listar usuários, estrutura aninhada (address, bank) | ✅ |

### **📈 Cobertura por Tipo de Teste**

| Tipo de Teste | Quantidade | Exemplos |
|---------------|------------|----------|
| **Testes Positivos** | 15+ | Login válido, produtos listados, criação OK |
| **Testes Negativos** | 12+ | Credenciais inválidas, token expirado, 404 |
| **Testes de Borda** | 8+ | IDs negativos, preços negativos, campos vazios |
| **Testes Data-Driven** | 4 | Múltiplas combinações de credenciais |
| **Testes de Performance** | 2 | Tempo resposta < 3 segundos |

### **🧪 Casos de Teste Implementados**

#### **Autenticação (`/auth/*`)**
- ✅ Login bem-sucedido (200 OK)
- ✅ Credenciais inválidas (400 Bad Request)
- ✅ Token válido para endpoint protegido (200 OK)
- ✅ Token inválido/expirado (500 Internal Server Error - inconsistência - de acordo com documentação deveria retornar 401)
- ✅ Token ausente (401 Unauthorized )

#### **Produtos (`/products/*`)**
- ✅ Listar todos produtos (200 OK)
- ✅ Buscar produto por ID (200 OK)
- ✅ Produto não encontrado (404 Not Found)
- ✅ Criar produto (201 Created)
- ✅ Paginação (skip/limit)
- ❌ Produto com preço negativo (201 Created - inconsistência - produto foi criado com preço negativo)
- ❌ Produto sem título (201 Created - inconsistência - produto foi criado sem titulo)

#### **Usuários (`/users`)**
- ✅ Listar todos usuários
- ✅ Validação estrutura completa
- ✅ Validação campos aninhados (address, bank)

## 🐛 Inconsistências Encontradas na API

Durante a execução dos testes automatizados, identificamos **4 inconsistências significativas** no comportamento da API que divergem das melhores práticas REST e da documentação esperada:

### **1. 🚨 Problema de Segurança: Token Inválido/Expirado**
- **Endpoint**: `GET /auth/products`
- **Comportamento Esperado**: `401 Unauthorized`
- **Comportamento Real**: `500 Internal Server Error`
- **Impacto**: Erro de servidor para problemas de autenticação mascara o real problema
- **Exemplo de Resposta**:
  ```json
  {
    "statusCode": 500,
    "message": "Internal Server Error"
  }