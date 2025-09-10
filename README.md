# Sistema de Eventos da Cidade – Java Console

Projeto desenvolvido como prática da disciplina **Programação de Soluções Computacionais**.  
Sistema simples de **cadastro e gerenciamento de eventos**, rodando em console, aplicando conceitos de **Programação Orientada a Objetos (POO)**.

---

## 🎯 Funcionalidades
- Cadastro de usuário (nome, e-mail e cidade);
- Cadastro de eventos (nome, endereço, categoria, data/hora e descrição);
- Categorias pré-definidas: SHOW, FESTA, ESPORTE, CONFERENCIA, FEIRA, OUTROS;
- Listagem de eventos em ordem cronológica;
- Confirmação e cancelamento de participação em eventos;
- Consulta de eventos:
  - Acontecendo agora;
  - Próximos;
  - Passados;
  - Por categoria;
- Persistência em arquivo `events.data` (eventos salvos mesmo após fechar o sistema);
- Uso de `LocalDateTime` para gerenciamento de datas e horários.

---

## 🛠 Tecnologias
- Linguagem: **Java SE 17**
- Paradigma: **Programação Orientada a Objetos**
- Persistência: **Arquivo texto (`events.data`)**

---

## ▶️ Como executar
1. Instale o **JDK 17** (ou superior).
2. Baixe este repositório.
3. No terminal, entre na pasta `src`:
   ```bash
   cd events_app/src
   javac *.java
   java Main

Estrutura de Classes (simplificada)
User: representa o usuário, com nome, e-mail, cidade e eventos confirmados.
Event: representa o evento, com nome, endereço, categoria, data/hora e descrição.
EventCategory: enumeração com categorias de eventos (SHOW, FESTA, ESPORTE etc.).
EventRepository: responsável por salvar e carregar os eventos do arquivo.
EventService: centraliza a lógica do sistema (listar, filtrar, confirmar presença).
Main: ponto de entrada do programa, responsável pelo menu e interação com o usuário.

Autor
Diego de Souza Cardoso 2025206833
