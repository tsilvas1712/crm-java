# Arquitetura do NT CRM

## Objetivo

O projeto usa uma separação MVC inspirada no fluxo do Laravel, adaptada para Java com Spark Java e Thymeleaf.

## Camadas

### `core`

Contém as abstrações compartilhadas:

- `Views`: renderiza templates Thymeleaf, aplica o layout padrão e oferece `renderStandalone`.
- `Controller`: classe-base dos controllers HTTP.
- `Model`: classe-base dos modelos de domínio.

### `routes`

Concentra o registro dos endpoints Spark. A classe `AppRoutes` conecta URLs aos métodos dos controllers.

### `controllers`

Recebe `Request` e `Response`, prepara os dados da página e delega a renderização para uma view.

Controllers não devem conter HTML.

### `views`

Classes que estendem `core.Views`. Elas apontam para o template correspondente e podem expor métodos específicos para cada tela.

Views não devem registrar rotas nem acessar diretamente detalhes do Spark.

### `templates`

Templates Thymeleaf. Views normais são fragmentos `content` inseridos em `layouts/main.html`. Páginas especiais podem ser completas e ser renderizadas com `renderStandalone`.

## Fluxo padrão

```text
GET /relatorios
  -> AppRoutes
  -> RelatoriosController.index()
  -> RelatoriosView.index(data)
  -> Views.render("relatorios/index", data)
  -> layouts/main.html + relatorios/index.html
```

## Convenções

- URLs ficam em `routes/AppRoutes.java`.
- Dados da página são montados no controller.
- O controller define `pageTitle` e `activePath`.
- O template de conteúdo deve usar `th:fragment="content"`.
- O layout padrão fica em `templates/layouts/main.html`.
- Páginas sem layout usam `renderStandalone`.
- Novos models devem estender `core.Model`.

## Hot reload

Execute `./scripts/dev.sh`. O script usa `inotifywait` para observar Java e templates. Ao detectar uma mudança, recompila e reinicia a aplicação. Em modo dev, `core.Views` usa `FileTemplateResolver` sem cache, apontando para `src/main/resources/templates`.
