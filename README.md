# Sistema de Gerenciamento de Eventos

## Visão Geral

O Sistema de Gerenciamento de Eventos é uma aplicação Java console desenvolvida para gerenciar cadastro de usuários e eventos, permitindo que usuários confirmem presença em eventos e visualizem suas confirmações.

## Arquitetura do Sistema

### Estrutura de Pacotes

```
src/
├── Main.java                 # Ponto de entrada da aplicação
├── controllers/              # Camada de controle
│   ├── EventController.java # Gerencia operações com eventos
│   ├── MenuController.java  # Controla o menu principal
│   └── UserController.java  # Gerencia operações com usuários
├── data/                     # Armazenamento de dados
│   ├── events.data          # Arquivo serializado de eventos
│   └── users.data           # Arquivo serializado de usuários
├── interfaces/               # Camada de interface com usuário
│   ├── EventInterface.java  # Interface para operações de eventos
│   └── UserInterface.java   # Interface para operações de usuários
├── models/                   # Classes de modelo
│   ├── Event.java           # Modelo de Evento
│   └── User.java            # Modelo de Usuário
└── utils/                    # Utilitários
    └── PrintLn.java         # Utilitário para output colorido
```

## Componentes do Sistema

### 1. Classe Main (`Main.java`)

**Responsabilidade:** Ponto de entrada da aplicação, inicialização dos componentes.

**Funcionalidades:**
- Inicializa Scanner para entrada de dados
- Cria instâncias dos controllers
- Configura interfaces
- Inicia o menu principal

**Código Principal:**
```java
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    EventController eventController = new EventController();
    UserController userController = new UserController();
    
    UserInterface userInterface = new UserInterface(sc, userController);
    EventInterface eventInterface = new EventInterface(sc, eventController);
    MenuController menuController = new MenuController(sc, userInterface, eventInterface);
    
    menuController.showMainMenu();
    sc.close();
}
```

### 2. Controllers

#### EventController (`controllers/EventController.java`)

**Responsabilidade:** Gerenciar operações CRUD de eventos e persistência de dados.

**Funcionalidades:**
- Adicionar novos eventos
- Listar eventos (ordenados por data)
- Salvar eventos em arquivo
- Carregar eventos do arquivo
- Gerenciar confirmações de presença

**Métodos Principais:**
- `addEvent(Event event)`: Adiciona um novo evento
- `getEvents()`: Retorna lista de eventos ordenados
- `saveEvents()`: Persiste eventos no arquivo
- `loadEvents()`: Carrega eventos do arquivo

**Armazenamento:** `data/events.data` (serialização Java)

#### UserController (`controllers/UserController.java`)

**Responsabilidade:** Gerenciar operações de usuários e persistência.

**Funcionalidades:**
- Adicionar usuários
- Listar usuários (ordenados por nome)
- Verificar existência de usuários
- Salvar/carregar usuários

**Restrição:** Sistema permite apenas um usuário cadastrado.

**Métodos Principais:**
- `addUser(User user)`: Adiciona novo usuário
- `hasAnyUser()`: Verifica se existe usuário
- `getFirstUser()`: Retorna o usuário cadastrado

**Armazenamento:** `data/users.data` (serialização Java)

#### MenuController (`controllers/MenuController.java`)

**Responsabilidade:** Controlar o fluxo do menu principal e navegação.

**Opções do Menu:**
1. Cadastrar Usuário
2. Cadastrar Evento
3. Listar Todos os Eventos
4. Confirmar/Cancelar Presença
5. Ver Meus Eventos Confirmados
0. Sair

### 3. Interfaces

#### EventInterface (`interfaces/EventInterface.java`)

**Responsabilidade:** Interface para interações relacionadas a eventos.

**Funcionalidades:**
- `registerEvent()`: Cadastro de novos eventos
- `listAllEvents()`: Listagem de todos os eventos
- `toggleEventConfirmation()`: Confirmar/cancelar presença
- `listConfirmedEvents()`: Listar eventos confirmados

**Validações:**
- Formato de data/hora: `dd/MM/yyyy HH:mm`
- Categorias pré-definidas
- Validação de data futura

#### UserInterface (`interfaces/UserInterface.java`)

**Responsabilidade:** Interface para operações de usuário.

**Funcionalidades:**
- `registerUser()`: Cadastro de novo usuário
- Validação de usuário único

### 4. Models

#### Event (`models/Event.java`)

**Atributos:**
- `name`: Nome do evento
- `address`: Endereço/local
- `category`: Categoria (FEIRA, EXPOSICAO, CONCERTO, TEATRO, ESPORTE, SOCIAL, OUTRO)
- `dateTime`: Data e hora do evento
- `description`: Descrição detalhada
- `userConfirmed`: Status de confirmação do usuário

**Validações:**
- Nome não pode ser vazio
- Endereço não pode ser vazio
- Categoria deve ser válida
- Data não pode ser no passado
- Descrição não pode ser vazia

**Status Automáticos:**
- `[ENCERRADO]`: Eventos passados
- `[OCORRENDO AGORA]`: Eventos em andamento (últimas 2 horas)
- `[PROGRAMADO]`: Eventos futuros

#### User (`models/User.java`)

**Atributos:**
- `name`: Nome completo
- `email`: Email válido
- `estado`: Sigla do estado (2 caracteres)

**Validações:**
- Nome não pode ser vazio
- Email deve ter formato válido
- Estado deve ser uma sigla válida dos 27 estados brasileiros

### 5. Utils

#### PrintLn (`utils/PrintLn.java`)

**Responsabilidade:** Fornecer métodos para output colorido e formatado.

**Cores Disponíveis:**
- Vermelho (erros)
- Verde (sucesso)
- Amarelo (avisos)
- Azul, Roxo, Ciano, Branco

**Métodos Especiais:**
- `printError()`: Formata mensagens de erro
- `printSuccess()`: Formata mensagens de sucesso
- `printHeader()`: Formata cabeçalhos de seções

## Fluxo de Funcionamento

### 1. Inicialização
1. Sistema carrega dados dos arquivos `.data`
2. Inicializa controllers e interfaces
3. Exibe menu principal

### 2. Cadastro de Usuário
- Sistema permite apenas um usuário
- Validação de email e estado
- Dados persistidos em `data/users.data`

### 3. Cadastro de Eventos
- Validação de todos os campos
- Categoria deve ser pré-definida
- Data deve ser futura
- Dados persistidos em `data/events.data`

### 4. Gerenciamento de Presença
- Usuário pode confirmar/cancelar presença
- Status salvo automaticamente
- Listagem de eventos confirmados

## Regras de Negócio

### Usuários
- **Apenas um usuário** pode ser cadastrado no sistema
- Email deve ter formato válido
- Estado deve ser sigla válida (27 estados brasileiros)

### Eventos
- **Categorias válidas:** FEIRA, EXPOSICAO, CONCERTO, TEATRO, ESPORTE, SOCIAL, OUTRO
- **Data não pode ser no passado**
- **Formato de data:** dd/MM/yyyy HH:mm
- **Status automático** baseado na data atual

### Persistência
- Dados salvos em formato binário (serialização Java)
- Arquivos localizados em diretório `data/`
- Carregamento automático na inicialização

## Tratamento de Erros

### Validações Implementadas
- Campos obrigatórios não vazios
- Formato de email válido
- Estado brasileiro válido
- Categoria de evento válida
- Data futura para eventos
- Formato de data/hora correto

### Mensagens de Erro
- Sistema utiliza cores para diferenciar tipos de mensagem
- Erros em vermelho
- Sucessos em verde
- Avisos em amarelo

## Requisitos de Execução

### Dependências
- Java 8+ (para uso de LocalDateTime)
- Nenhuma biblioteca externa necessária

### Estrutura de Diretórios
```
projeto/
├── src/                    # Código fonte
├── data/                   # Criado automaticamente
│   ├── events.data
│   └── users.data
└── README.md        # Este arquivo
```

### Compilação e Execução
```bash
# Compilar
javac *.java

# Executar
clear && java Main
```

## Possíveis Melhorias

### Funcionalidades
- [ ] Suporte a múltiplos usuários
- [ ] Sistema de login/authenticação
- [ ] Edição de eventos cadastrados
- [ ] Exclusão de eventos
- [ ] Filtragem de eventos por categoria
- [ ] Busca de eventos por nome
- [ ] Notificações de eventos próximos

### Técnicas
- [ ] Migração para banco de dados (H2, SQLite)
- [ ] Implementação de DAO pattern
- [ ] Uso de injeção de dependências
- [ ] Testes unitários
- [ ] Logging estruturado
- [ ] Interface gráfica (JavaFX/Swing)

### Arquitetura
- [ ] Separação mais clara entre camadas
- [ ] Uso de interfaces para controllers
- [ ] Implementação de Observer pattern para notificações
- [ ] Configuração externa (properties)

## Conclusão

O sistema atual oferece uma solução funcional para gerenciamento básico de eventos com interface console, persistência de dados e validações robustas. A arquitetura segue princípios básicos de organização em camadas, separando responsabilidades de forma clara entre controllers, interfaces e models.
