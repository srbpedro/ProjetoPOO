# Programação Orientada a Objetos 2025/2026

**Grupo 43**
- Maria Inês Machado - A111464
- Pedro Silva Ferreira - A97646
- Yohanna Peller - A112073 


---

## Índice
  - [1. Introdução](#1-introdução)
  - [2. Arquitetura](#2-arquitetura)
    - [2.1. Visão Geral](#21-visão-geral)
    - [2.2. Diagrama de Classes](#22-diagrama-de-classes)
      - [Figura 1: Diagrama de Classes](#figura-1-diagrama-de-classes)
  - [3. Funcionalidades Implementadas](#3-funcionalidades-implementadas)
    - [3.1. Gestão de Utilizadores](#31-gestão-de-utilizadores)
    - [3.2. Gestão de Casas](#32-gestão-de-casas)
    - [3.3. Gestão de Permissões (Políticas de Acesso)](#33-gestão-de-permissões-políticas-de-acesso)
    - [3.4. Gestão de Dispositivos](#34-gestão-de-dispositivos)
      - [Tabela 1: Classes concretas da hierarquia de dispositivos e respetivos atributos específicos](#tabela-1-classes-concretas-da-hierarquia-de-dispositivos-e-respetivos-atributos-específicos)
    - [3.5. Padrões de Desenho Utilizados](#35-padrões-de-desenho-utilizados)
    - [3.6. Instalação e Operação de Dispositivos](#36-instalação-e-operação-de-dispositivos)
    - [3.7. Interface com o Utilizador](#37-interface-com-o-utilizador)
      - [Tabela 2: Classes de vista](#tabela-2-classes-de-vista)
    - [3.8. Tratamento de Exceções](#38-tratamento-de-exceções)
      - [Tabela 3: Exceções personalizadas](#tabela-3-exceções-personalizadas)
  - [4. Conclusão](#4-conclusão)

## Índice de Figuras
- Figura 1: Diagrama de Classes

## Índice de Tabelas
- Tabela 1: Classes concretas da hierarquia de dispositivos e respetivos atributos específicos
- Tabela 2: Classes de vista
- Tabela 3: Exceções personalizadas

---

## 1. Introdução
O trabalho prático resolvido, criado no contexto da unidade curricular de Programação Orientada aos Objetos, apresenta o desenvolvimento da aplicação DomusControl, um sistema de automação residencial. O projeto teve como principal finalidade desenvolver uma plataforma capaz de gerir dispositivos inteligentes instalados em habitações, estas tais cujo acesso pode ser auferido a contas convidadas escolhidos pelo administrador.

A implementação orientada a objetos e inspirada pela arquitetura MVC contribuiu para a construção de uma solução modular, flexível e de manutenção simplificada. A interação com o utilizador é realizada através de menus em modo texto, suportados por classes auxiliares, como “Menu” e “Picker”, responsáveis por organizar a navegação e facilitar a utilização do sistema.

## 2. Arquitetura
### 2.1. Visão Geral
A estrutura do sistema é composta por três grandes camadas: a camada de **Modelo** (Model), que contém a lógica de negócio e os dados; a camada de **Visão** (View), responsável pela interação com o utilizador; e a camada de **Controlo** (Controller), que faz a ponte entre as duas primeiras.

**Camada Model (Modelo) – Representa o domínio do problema**

- `Account` e `AccountManager`: Gerem os utilizadores, incluindo a validação de credenciais e a unicidade dos identificadores.
- `House` e `HouseManager`: Gerem as casas, as suas divisões (`locations`) e os dispositivos a elas associados. A classe `House` contém mapas para relacionar divisões com dispositivos e vice-versa.
- `Policy` e `PolicyManager`: Implementam o modelo de permissões, distinguindo entre administradores e convidados (`guests`) para cada casa.
- `AbcDevice`, `Light`, `BulbLight`, `Shutter`: Representam a hierarquia de dispositivos. `AbcDevice` é uma classe abstrata que define os atributos comuns (identificador, marca, modelo, consumo), enquanto as classes derivadas especializam o comportamento com atributos como `brightness` ou `opening`, demonstrando o uso de herança e polimorfismo.

**Camada View (Visão) – Toda a interação com o utilizador**

- `EntryView`, `LoginView`, `HouseListView`, `HouseDetailsView`: Cada uma destas classes é responsável por um ecrã ou fluxo específico da aplicação. Utilizam as classes utilitárias `Menu` e `Picker` para apresentar opções e capturar escolhas do utilizador, garantindo uma experiência consistente e a reutilização de código.

**Camada Controller (Controlo) – Orquestra as ações do utilizador**

- `AppController`: Atua como fachada para as operações do sistema. Mantém o estado da sessão (quem está logado), delega a criação de contas no `AccountManager`, a gestão de casas no `HouseManager` e as permissões no `PolicyManager`. Ao isolar a lógica de negócio da interface, permite que a aplicação seja mais facilmente testável e modificável.

**Utilitários e Exceções**

- `Temperature`: Classe utilitária com métodos estáticos para conversão de temperaturas.
- `Menu`, `Picker`, `MenuItem`, `PickerItem`: Classes genéricas que facilitam a criação de interfaces de menu dinâmicas.
- `PreexistentResourceException`, `InexistentResourceException`, e outras: Hierarquia de exceções personalizadas para um tratamento de erros mais claro e específico.

## 2.2. Diagrama de Classes

A figura a seguir apresenta a representação da estrutura de classes:

#### Figura 1: Diagrama de Classes

---
## 3. Funcionalidades Implementadas

### 3.1. Gestão de Utilizadores

A gestão de utilizadores está totalmente implementada e funcional. A classe `Account` representa uma conta com um identificador único (`id`) e uma palavra-passe (`pwd`). A fábrica de objetos é a classe `AccountManager`, que armazena as contas numa HashMap e oferece métodos para adicionar, remover, consultar e validar credenciais.

O processo de criação de conta valida rigorosamente os dados de entrada através dos métodos `Account.validIdFormat()` e `Account.validPasswordFormat()`. O identificador não pode ser vazio ou conter apenas espaços. A palavra-passe não pode ser vazia e deve ter, no mínimo, 3 caracteres. Se o identificador já existir, é lançada uma `PreexistentResourceException`.

A autenticação é gerida pelo `AppController`, que mantém uma variável `accountLoggedIn`. O método `logIntoAccount` delega a verificação ao `AccountManager` e, em caso de sucesso, regista o identificador do utilizador como o da sessão ativa. Apenas após este passo o sistema considera que existe uma sessão iniciada, o que é verificado pelo método `isLoggedIn`. A funcionalidade de logout simplesmente define esta variável como null.

A listagem de todas as contas registadas está disponível no menu principal através do método `listAccounts`, demonstrando uma operação de consulta sobre o modelo.

### 3.2. Gestão de Casas

Apenas utilizadores autenticados podem criar e gerir casas. O método createHouse do `AppController` é invocado a partir da vista `ListHousesVie`v. Este método recebe um identificador único e uma morada, cria uma nova instância de House e adiciona-a ao `HouseManager`. Simultaneamente, regista uma `Policy` associada a essa casa no `PolicyManager`, definindo o utilizador atualmente autenticado como seu administrador. Se o identificador da casa já existir, é lançada uma `PreexistentResourceException`.

A consulta das casas a que um utilizador tem acesso é feita pelo método `listAccessibleHouses`. O `AppController` primeiro obtém do `PolicyManager` a lista de identificadores de casas para os quais o utilizador tem permissão (através do método `getAllResources` com um filtro `isAccessedBy`). De seguida, para cada identificador, consulta o `HouseManager` e devolve uma lista de objetos `House`. Esta lista é apresentada de forma dinâmica no menu principal, sendo atualizada a cada exibição.

A gestão das divisões (`locations`) de uma casa é também uma funcionalidade presente. Um administrador pode adicionar novas divisões através do método createLocation, que delega a operação a `House.insertLocation`. Esta operação falha se a divisão já existir. A listagem de divisões é obtida através de `getHouseLocations`.

### 3.3. Gestão de Permissões (Políticas de Acesso)

O sistema implementa um modelo de permissões completo para controlar o acesso às casas. A classe `Policy` é o núcleo deste modelo. Cada política armazena o identificador do administrador (`adminId`) e um conjunto (`HashSet`) de identificadores de convidados (`guestIds`).

Os métodos `isAdministeredBy` e `isAccessedBy` permitem verificar, de forma clara e declarativa, o nível de acesso de um dado utilizador. O método `isAccessedBy` retorna verdadeiro se o utilizador for o administrador ou se estiver presente no conjunto de convidados.

A classe `PolicyManager` atua como contentor para todas as políticas do sistema, mapeando cada identificador de casa à sua respetiva `Policy`. Durante a criação de uma casa, o `AppController` invoca automaticamente `policyManager.add()`, que cria uma nova política com o utilizador atual como administrador.

As operações de gestão de convidados são delegadas pelo `AppController` aos métodos `enlistGuest` e `delistGuest` da classe `Policy`. Estas operações incluem validações importantes: não é possível adicionar o próprio administrador como convidado, não é possível adicionar um convidado já existente, e não é possível remover um convidado que não esteja registado. Todas estas violações resultam no lançamento de exceções apropriadas

### 3.4. Gestão de Dispositivos

A gestão de dispositivos é sustentada por uma hierarquia de classes bem estruturada, demonstrando os conceitos de herança e polimorfismo. A classe abstrata AbcDevice define os atributos e comportamentos comuns a todos os dispositivos: um identificador único (`UUID`), marca, modelo e potência máxima (`maxWattage`). Esta classe também implementa o método clone e equals, garantindo a correta comparação de objetos.

#### Tabela 1: Classes concretas da hierarquia de dispositivos e respetivos atributos específicos
| Classe | Atributo | Regras de Domínio |
|:---|:---:|:---|
| `Light` | `brightness` (double) | O brilho é mantido no intervalo [0.0, 1.0] através de `Math.clamp.`|
| `Shutter` | `opening` (double), `secondsToOpen` (double) | A abertura é mantida no intervalo [0.0, 1.0]. |
| `Bulb` | `minTemp, maxTemp, temp` (int) | A temperatura (em Kelvin) é mantida entre os valores mínimo e máximo definidos. |

A classe `DeviceManager` é responsável por armazenar e gerir todos os dispositivos do sistema, utilizando uma HashMap que mapeia o `UUID` do dispositivo à sua instância. A classe garante a unicidade dos identificadores e oferece operações para adicionar, remover, consultar e atualizar dispositivos. É importante notar que o método get e add trabalham com cópias (clone) dos objetos, promovendo o encapsulamento.

A associação entre dispositivos e casas/divisões é gerida pela classe House. Esta utiliza duas estruturas de dados coordenadas: `locationDevices` (um Map<String, Set<UUID>>) que mapeia cada divisão para o conjunto de identificadores dos dispositivos nela instalados, e `deviceLocation` (um Map<UUID, String>) que mapeia cada dispositivo para a divisão onde se encontra. Esta bidirecionalidade permite consultas eficientes em ambos os sentidos.


### 3.5. Padrões de Desenho Utilizados

A implementação do sistema recorreu a três padrões de desenho (design patterns) fundamentais para garantir a flexibilidade, extensibilidade e robustez da aplicação, especialmente na camada de gestão de dispositivos.

**Padrão Strategy**

Uma vez que cada tipo de dispositivo (`Light`, `Shutter`, `Bulb`) apresenta comportamentos distintos tanto no momento da instalação (solicitação de parâmetros específicos) como no momento do ajuste (modificação de atributos como brilho, abertura ou temperatura), definiu-se cada uma destas operações como uma interface. O padrão Strategy permite que algoritmos distintos sejam encapsulados em classes separadas e que possam ser intercambiados em tempo de execução. Desta forma, a operação "instalar" executa-se de forma diferente consoante o tipo de aparelho, sem que a lógica condicional se espalhe pelo código.

Foram definidas duas interfaces base:
- `IfcDeviceInstallStrat`: responsável pela estratégia de instalação de um dispositivo.
- `IfcDeviceAdjustStrat`: responsável pela estratégia de ajuste (operação) de um dispositivo.

Para cada tipo de dispositivo concreto, implementaram-se as respetivas estratégias:
- `LightInstallStrat` e `LightAdjustStrat`
- `ShutterInstallStrat` e `ShutterAdjustStrat`
- `BulbInstallStrat` e `BulbAdjustStrat`

**Padrão Abstract Factory**

Uma vez que existem múltiplas operações (instalação e ajuste), e todas elas se executam de forma distinta consoante o tipo de dispositivo, tornou-se necessário um mecanismo centralizado para obter o par de estratégias correto para um determinado tipo. Foi implementada a classe `DeviceStrategyFactory` que atua como uma fábrica abstrata.

Esta classe mantém um mapeamento (`Map<String`, `StratTuple>`) onde cada tipo de dispositivo (e.g., "Shutter") está associado a um par contendo a sua estratégia de instalação e a sua estratégia de ajuste. Quando o sistema necessita de interagir com um dispositivo, basta fornecer o seu tipo à fábrica, que devolve as implementações corretas para todas as operações suportadas. Esta abordagem centraliza a criação dos objetos estratégia e elimina a necessidade de lógica condicional espalhada pela aplicação.

**Padrão Null Object**

Para garantir a robustez da fábrica abstrata e evitar exceções no caso de ser solicitado um tipo de dispositivo não reconhecido (ou ainda não implementado), aplicou-se o padrão Null Object. Em vez de retornar null ou lançar uma exceção, a `DeviceStrategyFactory` devolve um par de "estratégias nulas" – `NullInstallStrat` e `NullAdjustStrat`.

Estas estratégias nulas implementam as respetivas interfaces, mas os seus métodos não executam qualquer ação útil (apresentam uma mensagem "Unsupported device" e retornam). Esta abordagem respeita a estrutura do padrão, evita a necessidade de verificações defensivas (`if (strategy == null)`) por parte do código cliente, e permite que o fluxo do programa prossiga de forma graciosa mesmo quando confrontado com um tipo de dispositivo desconhecido.

Em suma, a combinação destes três padrões (Strategy, Abstract Factory e Null Object) confere à aplicação uma arquitetura flexível, extensível (adicionar um novo tipo de dispositivo requer apenas criar as novas classes estratégia e registá-las na fábrica) e resiliente a erros.

### 3.6. Instalação e Operação de Dispositivos

As funcionalidades de instalação e operação de dispositivos são concretizadas através dos padrões descritos na secção anterior.

O método `installDevice` no `AppController` orquestra o processo: recebe um dispositivo, clona-o para evitar exposição direta do estado interno, adiciona-o ao `DeviceManager` e regista a sua associação na `House` correspondente (casa e divisão). Na camada de vista, a `DeviceStrategyFactory` é responsável por, dado um tipo de dispositivo, fornecer a estratégia de instalação e a estratégia de ajuste adequadas.

A vista `LocationView` gera dinamicamente um item de menu para cada dispositivo instalado numa divisão, associando-o à respetiva estratégia de ajuste obtida através da fábrica. Quando o utilizador seleciona um dispositivo, o sistema apresenta o seu estado atual, solicita um novo valor (após validação através de `NumberUtils.requireRange`) e invoca updateDevice para persistir a alteração.

### 3.7. Interface com o Utilizador

A interface do utilizador é totalmente funcional e foi construída inteiramente em modo texto, com recurso a componentes reutilizáveis que promovem a consistência e a redução de código duplicado.

As principais classes de vista e suas responsabilidades são apresentadas na Tabela 2.

#### Tabela 2: Classes de vista
| Classe | Responsabilidade |
|:---|:---|
| `StartView` | Ponto de entrada da aplicação, inicia a vista de login. |
| `LoginView` | Apresenta o menu de autenticação (login, registo, listar contas). |
| `ListHousesView` | Apresenta as casas acessíveis e permite criar uma nova casa. |
| `HouseView` | Apresenta os detalhes de uma casa (divisões, opções de administrador). |
| `LocationView` | Apresenta os dispositivos de uma divisão, permite instalar/desinstalar. |

O núcleo da interface são as classes utilitárias `Menu` e `Picker`. A classe `Menu` permite criar menus de opções com itens estáticos ou gerados dinamicamente através de um `Supplier`. A classe `MenuItem` encapsula um rótulo, uma ação (`Runnable`) e uma pré-condição (`BooleanSupplier`) que determina se a opção está disponível. Esta funcionalidade é usada, por exemplo, para mostrar opções de administração apenas quando o utilizador é administrador da casa. A classe `Picker` é uma variação do Menu que retorna um valor do tipo `T`, sendo ideal para cenários de seleção, por exemplo escolher um convidado para tirar da lista.

Todas as operações que podem lançar exceções são envolvidas em blocos try-catch. As mensagens de erro são apresentadas ao utilizador de forma clara, permitindo-lhe compreender a razão de uma falha (e.g., "House \"X\" already exists.", "Invalid credentials!", "Account not found.").

### 3.8. Tratamento de Exceções

O projeto implementa uma hierarquia de exceções personalizadas que permite um tratamento de erros nformativo, como apresenta a Tabela 3:

#### Tabela 3: Exceções personalizadas
| Exceção | Pacote | Utilização |
|:---|:---|:---|
| `PreexistentResourceException` | `utils.exceptions` | Lançada quando se tenta criar um recurso com um identificador já existente (conta, casa, divisão, convidado). |
| `InexistentResourceException` | `utils.exceptions` | Lançada quando se tenta aceder a um recurso que não existe (conta, casa, política). |
| `BadIdFormatAccountException` | `accounts.exceptions` | Lançada quando o formato do identificador de conta é inválido (vazio). |
| `BadPwdFormatAccountException` | `accounts.exceptions` | Lançada quando a palavra-passe não respeita os requisitos de tamanho mínimo. |
| `LoggedOutException` | `presentation.controllers.exceptions` | Lançada quando uma operação que requer autenticação é invocada sem sessão ativa. |

Esta abordagem permite que cada camada da aplicação reaja às exceções de forma apropriada. As validações são feitas nas classes de modelo, que lançam as exceções. O AppController pode tratá-las ou propagá-las, e a camada de vista captura-as para apresentar mensagens de erro amigáveis ao utilizador. As classes NumberUtils e ConsoleUtils também contribuem para o tratamento de erros, fornecendo métodos utilitários que encapsulam validações comuns.

---
## 4. Conclusão
O projeto DomusControl implementa na totalidade os requisitos base do enunciado, incluindo a gestão de utilizadores, casas, divisões, dispositivos e permissões (admin/guest). A arquitetura em três camadas (Model-View-Control) encontra-se bem estruturada, com recurso a padrões de desenho como Strategy, Abstract Factory e Null Object, que conferem flexibilidade e extensibilidade à gestão de dispositivos. A interface com o utilizador, construída com as classes utilitárias `Menu` e `Picker`, é funcional e consistente. Contudo, o projeto não desenvolveu mais funcionalidades como um mecanismo de persistência em ficheiro, o que seria facilitado devido ao desacoplamento do estado (os gestores relacionam entidades através de identificadores em vez de referências diretas).

Em suma, ainda que o trabalho não tenha cumprido todos os requisitos apresentados, revelou-se um bom aprendizado na aplicação dos princípios da programação orientada a objetos, nomeadamente ao nível da separação de camadas, utilização de padrões de desenho e construção de uma interface modular e reutilizável.
