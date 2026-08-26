# NT CRM

Aplicação CRM em Java 8 usando Spark Java, Thymeleaf, Tailwind CSS e Maven.
O projeto segue uma arquitetura MVC simples, com classes separadas para rotas, controllers, views e modelos.

## Requisitos

- JDK 8 ou superior
- Maven 3.8 ou superior
- Linux com `inotifywait` para usar o hot reload
- Internet para carregar o Tailwind Play CDN no navegador

## Executar a aplicação

Compile e execute normalmente:

```bash
mvn compile exec:java
```

A aplicação inicia em:

```text
http://localhost:8080
```

Para parar o servidor, use `Ctrl+C`.

## Hot reload

Durante o desenvolvimento, use:

```bash
./scripts/dev.sh
```

O script observa automaticamente:

- `src/main/java`: recompila e reinicia a aplicação quando uma classe Java muda.
- `src/main/resources`: reinicia a aplicação e usa os templates diretamente do código-fonte.

Assim, você não precisa parar e iniciar manualmente o projeto a cada alteração. O modo de desenvolvimento é ativado com `-Ddev=true`.

Se `inotifywait` não estiver instalado no Linux:

```bash
sudo apt install inotify-tools
```

O hot reload reinicia a JVM quando uma alteração Java é detectada. Isso é esperado: mudanças em classes Java precisam ser recompiladas. Alterações nos templates são lidas sem cache no modo dev.

## Arquitetura

```text
src/main/java/br/com/ntsistemasweb/
├── App.java                         # Ponto de entrada
├── core/
│   ├── Controller.java              # Base dos controllers
│   ├── Model.java                   # Base dos models
│   └── Views.java                   # Renderização e layout padrão
├── controllers/
│   ├── ClientesController.java
│   └── DashboardController.java
├── routes/
│   └── AppRoutes.java               # Registro das rotas HTTP
└── views/
    ├── ClientesView.java
    └── DashboardView.java

src/main/resources/templates/
├── layouts/main.html                # Layout padrão com sidebar e header
├── fragments/heroicons.html         # Fragmentos reutilizáveis de ícones Heroicons
├── dashboard.html                   # Fragmento da dashboard
└── clientes/formulario.html         # Fragmento do formulário
```

### Fluxo de uma requisição

```text
App
  -> AppRoutes
      -> Controller
          -> View
              -> core.Views
                  -> Thymeleaf + layout
```

A classe `App` somente configura a porta e registra as rotas. A regra da rota fica no controller, a escolha do template fica na view e a renderização fica em `core.Views`.

## Criar uma nova página

### 1. Criar a view Java

Crie uma classe em `views` estendendo `Views`:

```java
package br.com.ntsistemasweb.views;

import java.util.Map;

import br.com.ntsistemasweb.core.Views;

public class RelatoriosView extends Views {

    public String index(Map<String, Object> data) {
        return render("relatorios/index", data);
    }
}
```

### 2. Criar o controller

Crie um controller estendendo `Controller`:

```java
package br.com.ntsistemasweb.controllers;

import java.util.HashMap;
import java.util.Map;

import br.com.ntsistemasweb.core.Controller;
import br.com.ntsistemasweb.views.RelatoriosView;
import spark.Request;
import spark.Response;

public class RelatoriosController extends Controller {

    private final RelatoriosView view = new RelatoriosView();

    public String index(Request request, Response response) {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("pageTitle", "Relatórios");
        data.put("activePath", "/relatorios");

        return view.index(data);
    }
}
```

### 3. Criar o template

Crie `src/main/resources/templates/relatorios/index.html` como um fragmento chamado `content`:

```html
<main xmlns:th="http://www.thymeleaf.org" th:fragment="content">
    <div class="mb-6">
        <h2 class="text-2xl font-bold text-slate-900">Relatórios</h2>
        <p class="mt-1 text-sm text-slate-500">Acompanhe os resultados do CRM.</p>
    </div>

    <section class="rounded-lg border border-slate-200 bg-white p-6 shadow-sm">
        Conteúdo do relatório
    </section>
</main>
```

Não crie `html`, `head` ou `body` nessa view. O arquivo `layouts/main.html` já fornece essa estrutura.

### 4. Registrar a rota

Adicione o controller em `AppRoutes`:

```java
private final RelatoriosController relatoriosController;

public AppRoutes() {
    this.dashboardController = new DashboardController();
    this.clientesController = new ClientesController();
    this.relatoriosController = new RelatoriosController();
}

public void register() {
    get("/", dashboardController::index);
    get("/clientes/novo", clientesController::novo);
    get("/relatorios", relatoriosController::index);
}
```

## Adicionar uma opção no menu

Edite `src/main/resources/templates/layouts/main.html` e adicione um link dentro de `<nav>`:

```html
<a href="/relatorios"
    th:classappend="${#strings.equals(activePath, '/relatorios')} ? ' bg-teal-600 text-white shadow-sm' : ' text-slate-300 hover:bg-slate-800 hover:text-white'"
    class="flex items-center rounded-md px-3 py-2.5 text-sm font-medium transition">
    <span class="mr-3 w-5 text-center">▣</span> Relatórios
</a>
```

O controller deve enviar `activePath` com o mesmo valor da URL para o item ficar destacado.

## Heroicons no HTML

Os ícones Heroicons estão disponíveis em `src/main/resources/templates/fragments/heroicons.html` como fragmentos Thymeleaf, para uso direto em qualquer template.

Exemplo:

```html
<th:block th:replace="~{fragments/heroicons :: home('mr-2 h-5 w-5')}"></th:block>
```

O texto passado no fragmento é a classe CSS aplicada no `<svg>` para controlar tamanho, margem e cor com Tailwind.

## Páginas sem o layout

Para login, recuperação de senha, páginas públicas ou erros que não devem ter sidebar, use `renderStandalone` na view:

```java
public String login(Map<String, Object> data) {
    return renderStandalone("auth/login", data);
}
```

O template standalone deve conter sua própria estrutura HTML completa.

## Models

Models novos devem estender `core.Model`:

```java
package br.com.ntsistemasweb.models;

import br.com.ntsistemasweb.core.Model;

public class Cliente extends Model {
    private String nome;
    private String email;
}
```

A persistência é feita pela camada `repositories`, enquanto `services` concentra as regras de negócio e validações. Os models são POJOs de domínio e estendem `core.Model`.

## Banco e migrações

O projeto usa PostgreSQL via JDBC e executa automaticamente as migrações Flyway antes de iniciar o servidor. A configuração local padrão está em `src/main/resources/application.properties`:

```properties
db.url=jdbc:postgresql://localhost:5432/nt_crm
db.username=postgres
```

Não versione senhas. Configure a credencial do PostgreSQL por variável de ambiente antes de iniciar a aplicação:

```bash
export DB_PASSWORD='sua-senha-local'
```

Também é possível sobrescrever URL e usuário com `DB_URL` e `DB_USERNAME`.

Crie o banco local uma única vez:

```bash
createdb -U postgres nt_crm
```

Ao executar `mvn compile exec:java`, o Flyway criará a tabela `clientes` a partir das migrações em:

```text
src/main/resources/db/migration/
```

Use o padrão de nome do Flyway, por exemplo:

```text
V1__create_clientes_table.sql
```

## Observações

- O Tailwind está usando o Play CDN, adequado para desenvolvimento.
- Para produção, recomenda-se configurar um build local do Tailwind.
- O Java do projeto está configurado para source/target 1.8.
