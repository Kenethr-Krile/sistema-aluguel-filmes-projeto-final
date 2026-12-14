#  Sistema de Aluguel de Filmes

Projeto final desenvolvido para a disciplina de Lógica de Programação, focado no gerenciamento completo de uma locadora de filmes em Java via terminal, utilizando de manipulação de arquivos via .txt

---

##  Informações Acadêmicas

* **Professor:** Victor Moak da Silva Souza
* **Turma:** G104190

###  Alunos (Grupo 01)
* José Fernandes dos Santos Neto
* Angelo de Souza Costa
* Igor Aguiar
* Yuri Aguiar

---

##  Critérios de Avaliação Atendidos

* [x] Interface de terminal clara, organizada e bem estruturada para o usuário.
* [x] Operações modularizadas em classes e métodos especializados.
* [x] Menu interativo contínuo executado em loop até que o usuário escolha encerrar o sistema (`0 - Sair`).
* [x] Tratamento e validação de entradas e possíveis erros (leitura segura de números, datas, arquivos inexistentes e bloqueio de locações duplicadas).
* [x] Projeto versionado e publicado no GitHub.
* [x] **(Ponto Extra)** Leitura e gravação persistente dos dados em arquivos `.txt` (`UTF-8`).

---

##  Funcionalidades do Sistema

### Requisitos Base (Grupo 01)
* [x] **Autenticação (Login):** Validação de usuário e senha via `credenciais.txt` com limite de 3 tentativas.
* [x] **Gestão de Filmes:** Cadastro, listagem completa e remoção de filmes por código.
* [x] **Gestão de Clientes:** Cadastro e listagem completa de clientes com código identificador.
* [x] **Simulação de Locação:** Cálculo prévio de valor total e data prevista de devolução com base na diária e quantidade de dias.
* [x] **Cadastro de Locação:** Registro de aluguel vinculando código do filme e código do cliente, exibindo catálogos para consulta rápida.
* [x] **Consultas e Relatórios:**
  * Busca de locações por código ou título do filme.
  * Busca de locações por código ou nome do cliente.
  * Listagem geral de locações com filtro por status (**Atuais/Pendentes**, **Devolvidas** ou **Todas**).
  * Relatório de locações por período (`DD/MM/AAAA`), com cálculo automático do faturamento total.

### Funcionalidades Extras Implementadas
* [x] **Devolução de Filmes:** Registro de baixa de locações ativas (`ALUGADO` → `DEVOLVIDO`), listando apenas itens pendentes.
* [x] **Cálculo Automático de Multa:** Verificação de atraso na devolução (`R$ 2,50` por dia excedente) somada ao valor final.
* [x] **Controle de Disponibilidade:** Bloqueio automático caso o usuário tente alugar um filme que já esteja emprestado e aguardando devolução.

---

##  Estrutura do Projeto

```text
projetofinalaluguel/
├── MenuInterativo.java      # Classe principal (Main), fluxo de login e menu
├── CadastrarFilmes.java     # Gravação de filmes em filmes.txt
├── Filmes.java              # Modelo e coleta de dados de filmes
├── RemoverFilmes.java       # Exclusão de filmes por código
├── CadastrarClientes.java   # Gravação de clientes em clientes.txt
├── Clientes.java            # Modelo e coleta de dados de clientes
├── CadastrarLocacao.java    # Simulação, validação de disponibilidade e registro de locações
├── DevolverLocacao.java     # Baixa de locações e cálculo de multa por atraso
├── ListaFuncao.java         # Listagens, filtros de status, buscas e cálculo de faturamento
├── Safely.java              # Leitura e validação segura de entradas do teclado
├── credenciais.txt          # Credenciais de acesso (login:senha)
├── filmes.txt               # Base de dados dos filmes
├── clientes.txt             # Base de dados dos clientes
└── locacoes.txt             # Histórico de locações e status
```

## Como Executar

### 1. Clonando o repositório

```bash
git clone https://github.com/Kenethr-Krile/sistema-aluguel-filmes-projeto-final
```
### 2. Acessando a Pasta.
```bash
cd sistema-aluguel-filmes-projeto-final
```
### 3. Executando o sistema

Via Terminal (Git Bash / Linux / macOS):
```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/projetofinalaluguel/*.java
java -cp build/classes projetofinalaluguel.MenuInterativo
```
### 4. Acesso ao Sistema

O acesso atualmente é feito atraves de um login e senha generico guardados no credenciais.txt, o lado esquerdo é o login e o direito é a senha.
```bash
Exemplo
Login:Senha
```

