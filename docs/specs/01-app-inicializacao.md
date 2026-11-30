# Spec 01 — Aplicação que inicializa o sistema

Branch: `feature/persistencia` (a partir de `develop`). Implementar nesta mesma branch, depois desta spec.

## Objetivo

Ter uma aplicação de console que cria o `Sistema` e fica no menu até o usuário finalizar. Esta é a entrada do trabalho. O `T2Application` (Spring/Vaadin) permanece como está e não é a entrada desta spec.

## Onde fica

- Classe nova: `com.trabalho.t2.app.App`, com `public static void main(String[] args)`.
- `App` instancia um `Sistema` e só conversa com ele. Não acessa `CadastroPartido`, `CadastroLocalidade` nem `CadastroCandidato`.

## Menu

O `main` entra num loop. A cada volta imprime:

```
12. Salvar dados
13. Carregar dados
14. Finalizar sistema
Opção:
```

Lê uma linha.

- Vazio ou texto que não seja inteiro: imprime `Opção inválida.` e volta ao menu.
- `12`: lê o nome do arquivo uma vez e chama `sistema.salvarDados(nome)`. Imprime a `String` devolvida e volta ao menu.
- `13`: igual, com `sistema.carregarDados(nome)`.
- `14`: sai do loop. O `main` termina e a JVM encerra. Detalhe na spec 04.
- Qualquer outro inteiro: `Opção inválida.` e volta ao menu.

As opções 1 a 11 não entram nesta branch. O `switch` fica com um `case` por opção, para uma opção nova ser só mais um `case`.

## Leitura do nome do arquivo

Só nas opções 12 e 13, uma única leitura, sem repetir se der erro:

```
Nome do arquivo (sem extensão):
```

A linha passa por `trim` e segue inteira para o `Sistema`. Quem valida é o `Sistema` (specs 02 e 03). O `App` não pede o nome de novo.

## Scanner

Um `Scanner` em `System.in` durante toda a execução. Não fechar `System.in` no meio do loop.

## Critérios de aceite

- Subir o `App` mostra o menu sem iniciar o Spring.
- Opção inválida não derruba o processo e o menu aparece de novo.
- Nas opções 12 e 13 o nome é lido uma vez e a mensagem devolvida pelo `Sistema` aparece no console.
- A opção 14 encerra o processo.
