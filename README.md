# 🚀 Automação de Testes de API com RestAssured para Sicredi

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![RestAssured](https://img.shields.io/badge/RestAssured-5.3.0-blue)
![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-yellow)
![GitLab CI/CD](https://img.shields.io/badge/GitLab-CI/CD-green)

Framework de automação de testes de API desenvolvido em Java utilizando RestAssured, TestNG e Maven.

## 📋 Índice

- [📌 Visão Geral](#-visão-geral)
- [✨ Funcionalidades](#-funcionalidades)
- [🛠️ Tecnologias Utilizadas](#️-tecnologias-utilizadas)
- [🏗️ Estrutura do Projeto](#️-estrutura-do-projeto)
- [🚀 Configuração do Ambiente](#-configuração-do-ambiente)
- [📝 Executando os Testes](#-executando-os-testes)
- [🧪 Exemplos de Testes](#-exemplos-de-testes)
- [📊 Relatórios](#-relatórios)
- [🤝 Contribuindo](#-contribuindo)
- [📄 Licença](#-licença)

## 📌 Visão Geral

Este projeto implementa um framework completo para automação de testes de APIs REST, seguindo as melhores práticas de desenvolvimento de testes automatizados.

## ✨ Funcionalidades

- ✅ Testes de endpoints REST (GET, POST)
- ✅ Validação de status codes e response bodies
- ✅ Suporte a autenticação (Bearer Token, Basic Auth)
- ✅ POJOs para desserialização de JSON responses
- ✅ Data-driven testing com TestNG DataProviders
- ✅ Configuração centralizada de endpoints e constantes
- ✅ Logging detalhado de requests e responses
- ✅ Integração com GitLab CI/CD
- ✅ Relatórios de execução (Allure, TestNG)

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| **Java** | 11+ | Linguagem principal |
| **RestAssured** | 5.3.0 | Cliente HTTP para testes |
| **TestNG** | 7.8.0 | Framework de testes |
| **Maven** | 3.8+ | Gerenciador de dependências |
| **Jackson** | 2.15.2 | Desserialização JSON |
| **Gson** | 2.10.1 | Manipulação JSON |
| **SLF4J** | 2.0.9 | Logging |
| **Allure** | 2.22.0 | Relatórios (opcional) |

## 🚀 Configuração do Ambiente

### Pré-requisitos

1. **Java JDK 11+** - [Download](https://adoptium.net/)
2. **Maven 3.8+** - [Download](https://maven.apache.org/)
3. **IntelliJ IDEA** (recomendado) - [Download](https://www.jetbrains.com/idea/)
4. **Git** - [Download](https://git-scm.com/)

### Passos de Instalação

1. **Clone o repositório:**
   ```bash
   git clone https://gitlab.com/victorhugosiqueira-group/VictorHugoSiqueira-sicredi.git
   cd VictorHugoSiqueira-sicredi


**Execute o build inicial:**
mvn clean compile


**Executar com suite TestNG:**
mvn test -DsuiteXmlFile=src/test/resources/testng.xml

**Executar uma classe específica:**
mvn test -Dtest=UsersPojoTest

   👨‍💻 Autor
Victor Hugo Siqueira

Email: huggofernandes@hotmail.com

LinkedIn: https://www.linkedin.com/in/victor-fernandes-siqueira/

GitLab: @victorhugosiqueira
