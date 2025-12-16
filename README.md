# 🚀 Automação de Testes de API com RestAssured para SICREDI

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![RestAssured](https://img.shields.io/badge/RestAssured-5.3.0-blue)
![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-yellow)
![GitLab CI/CD](https://img.shields.io/badge/GitLab-CI/CD-green)

Framework de automação de testes de API desenvolvido para validação de endpoints REST utilizando Java, RestAssured e TestNG.

## 📋 Informações do Projeto

### **🎯 Objetivo**
Automatizar testes de endpoints API REST para garantir qualidade, performance e confiabilidade dos serviços.

### **📊 Cobertura Atual**
- ✅ Autenticação (`POST /auth/login`)
- ✅ Usuários (`GET /users`, `GET /users/{id}`)
- ✅ Validação de status codes
- ✅ Validação de schemas JSON
- ✅ Testes data-driven serão executados ao rodar o arquivo AuthDataDrivenTests.java
- ✅ Performance básica foi testada ao colocar timeouts ao esperar as respostas das requisições

## 🚀 Como Executar

### **Pré-requisitos**
- Java JDK 11+
- Maven 3.8+
- Git
- IDE (IntelliJ IDEA recomendado)

### **🔧 Configuração do Ambiente**

1. **Clone o repositório:**
```bash
git clone https://gitlab.com/victorhugosiqueira-group/VictorHugoSiqueira-sicredi.git
cd VictorHugoSiqueira-sicredi


### Passos de Instalação

1. **Clone o repositório:**
   ```bash
   git clone https://gitlab.com/victorhugosiqueira-group/VictorHugoSiqueira-sicredi.git
   cd VictorHugoSiqueira-sicredi


### Execute o build inicial:

bash:
mvn clean compile

### Executar com suite TestNG:
bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml

### Executar uma classe específica:
bash
mvn test -Dtest=UsersPojoTest



### Autor
Victor Hugo Siqueira
Email: huggofernandes@hotmail.com
LinkedIn: https://www.linkedin.com/in/victor-fernandes-siqueira/
GitLab: @victorhugosiqueira