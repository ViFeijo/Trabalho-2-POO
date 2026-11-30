# Spec 02 — Salvar dados

Branch: `feature/persistencia`. Depende da spec 01 para o menu. O formato definido aqui é o mesmo que a spec 03 lê.

## Enunciado

O usuário informa, uma única vez, o nome do arquivo sem extensão (exemplo: `SALVO`). O sistema grava todos os dados cadastrados em um ou mais arquivos. Se algo falhar, mostra uma mensagem de erro.

## Onde fica

- `Sistema.salvarDados(String nomeArquivo): String`
- Classe nova no mesmo pacote dos cadastros: `com.trabalho.t2.dados.Persistencia`
- `Sistema` delega a gravação para `Persistencia`. `Persistencia` lê os cadastros por cópia (`getPartidos`, `getLocalidades`, `getCandidatos`) e não guarda estado.

A lista `Partido.candidatos` não é fonte da verdade e não é gravada. O que vale é a lista do `CadastroCandidato`.

## Nome informado

Rejeitar, com a mensagem de erro abaixo, quando o nome:

- é `null` ou fica vazio depois do `trim`
- contém `.`, `/`, `\` ou `..`
- tem qualquer caractere que não seja letra, dígito, `_` ou `-`

`SALVO` é válido. `SALVO.txt` não é: a extensão é do sistema, não do usuário.

## Arquivos

Diretório `dados/`, criado na pasta de execução se não existir. Três arquivos, UTF-8, uma linha por registro, campos separados por `;`, quebra `\n`, sem cabeçalho:

- `dados/<nome>.partidos` — `codigo;nome`
- `dados/<nome>.localidades` — `qtdEleitores;cep;nome;tipo`
- `dados/<nome>.candidatos` — `classe;numero;nome;situacao;codigoPartido;cep;extra`

`tipo` é o nome do enum: `NACIONAL`, `ESTADUAL` ou `MUNICIPAL`.

`classe` é o nome simples da instância: `Candidato`, `Presidente` ou `Governador`. `extra` fica vazio para `Candidato`, é o patrimônio (`Double.toString`, ponto decimal) para `Presidente` e a escolaridade para `Governador`. A situação é gravada como está na memória, inclusive `pré-candidato`.

Lista vazia gera arquivo vazio. A ordem gravada é a ordem da lista em memória.

Se algum nome, situação ou escolaridade contiver `;` ou quebra de linha, não grava nada e devolve erro. Sem isso a carga não conseguiria separar os campos.

## Gravação

1. Validar o nome.
2. Montar o texto dos três arquivos em memória.
3. Gravar três temporários (`<nome>.partidos.tmp` e os equivalentes) dentro de `dados/`.
4. Só depois dos três temporários prontos, substituir os arquivos finais.
5. Apagar temporário que sobrar.

Se qualquer passo falhar, apagar os temporários e devolver erro. Não devolver sucesso com gravação pela metade.

## Mensagens

- Sucesso: `Dados salvos com sucesso.`
- Qualquer problema (nome inválido, dado com `;`, pasta ou disco): `Erro ao salvar os dados.`

O método devolve a mensagem. Quem imprime é o `App`. Não lançar a exceção até o console.

## Critérios de aceite

- Com partidos, localidades e candidatos na memória, `SALVO` gera os três arquivos e o retorno é a mensagem de sucesso.
- Sistema vazio também grava (três arquivos vazios) e é sucesso.
- Nome vazio, nome com extensão ou falha de disco devolve `Erro ao salvar os dados.` e o `App` não pergunta o nome outra vez.
- `Presidente` e `Governador` saem com a classe e o campo extra corretos.
- A lista interna de `Partido` não aparece no arquivo.
