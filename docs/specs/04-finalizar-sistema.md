# Spec 04 — Finalizar sistema

Branch: `feature/persistencia`. A opção entra no menu da spec 01.

## Enunciado

Finalizar o sistema termina a execução.

## Comportamento

A opção `14` sai do loop do `App`. O `main` retorna e o processo acaba.

- Sem pergunta de confirmação.
- Sem gravar sozinho o que está na memória.
- Sem mensagem extra: o enunciado só pede encerrar.
- Não usar `System.exit`. Deixar o `main` terminar é o fim da execução.
- Os arquivos já gravados em `dados/` permanecem. O que existe só na memória se perde, porque o processo acabou.

## Critérios de aceite

- No menu, `14` encerra o programa e o console volta ao shell.
- Encerrar no meio da sessão não altera os arquivos que já tinham sido salvos.
- Uma opção inválida digitada antes não impede o `14` de encerrar.
