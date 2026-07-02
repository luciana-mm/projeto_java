# Projeto Desktop - Java Swing com PostgreSQL

Este repositório contém uma aplicação desktop desenvolvida em **Java**, utilizando a biblioteca **Swing (JFrame)** para a construção da interface gráfica (GUI) e **PostgreSQL** como banco de dados relacional. 

O projeto foi desenvolvido como atividade acadêmica prática para o curso de Ciência da Computação da Universidade do Extremo Sul Catarinense (UNESC), aplicando conceitos fundamentais de programação orientada a objetos (POO) e arquitetura de software em camadas.

## Tecnologias Utilizadas

* **Linguagem:** Java
* **Interface Gráfica:** Java Swing (JFrame)
* **Banco de Dados:** PostgreSQL (Driver JDBC: `postgresql-42.2.5.jar`)
* **IDE:** IntelliJ IDEA
* **Arquitetura:** Padrão de projeto baseado em camadas (MVC / DAO)

## Arquitetura do Projeto

O código-fonte (`src`) está organizado nas seguintes responsabilidades:

* **`model`**: Classes de modelo que representam as entidades do sistema.
* **`dao`**: Data Access Object - Responsável pela comunicação direta com o banco de dados (inserir, atualizar, deletar e buscar).
* **`service`**: Contém a lógica de negócios da aplicação, fazendo a ponte entre as telas e o DAO.
* **`database`**: Configurações e classes de conexão com o banco de dados.
* **`exceptions`**: Classes personalizadas para tratamento de erros e exceções do sistema.
* **`TelasFront/view`**: Classes responsáveis pela interface gráfica da aplicação com o usuário (JFrames, JPanels, etc).
* **`Main`**: Ponto de partida (entry point) para iniciar a aplicação.

##  Como executar o projeto

### Pré-requisitos
* Ter o **Java JDK** instalado.
* Ter o **PostgreSQL** instalado e rodando na sua máquina.
* Ter o **IntelliJ IDEA** instalado.

### Passo a Passo

1. Faça o clone deste repositório:
   ```bash
   git clone [https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git](https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git)
