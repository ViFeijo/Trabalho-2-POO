# Spec 03 — Carregar dados

Branch: `feature/persistencia`. Lê exatamente o formato da spec 02. O menu que dispara esta operação está na spec 01.

## Enunciado

O usuário informa, uma única vez, o nome do arquivo sem extensão (exemplo: `SALVO`). O sistema carrega todos os dados gravados antes. Se algo falhar, mostra uma mensagem de erro e o que já estava na memória continua valendo.

## Onde fica

- `Sistema.carregarDados(String nomeArquivo): String`
- A leitura fica em `Persistencia`, no pacote `com.trabalho.t2.dados`.
- Para trocar o conteúdo sem expor a lista mutável, cada cadastro ganha um método de reposição, visível no pacote:
  - `CadastroPartido.substituirPartidos(ArrayList<Partido> partidos)`
  - `CadastroLocalidade.substituirLocalidades(ArrayList<Localidade> localidades)`
  - `CadastroCandidato.substituirCandidatos(ArrayList<Candidato> candidatos)`

`substituirCandidatos` troca a lista e não reordena. A ordem do arquivo é a ordem que volta para a memória.

## Nome e arquivos

A validação do nome é a mesma da spec 02. Os arquivos lidos são:

- `dados/<nome>.partidos`
- `dados/<nome>.localidades`
- `dados/<nome>.candidatos`

Os três precisam existir. Faltar um é erro, sem carga parcial.

## Leitura

A carga só substitui a memória depois de interpretar os três arquivos por completo.

1. Partidos: um `Partido` por linha. Código repetido no arquivo é erro.
2. Localidades: um `Localidade` por linha, com `TipoLocalidade.valueOf`. CEP repetido é erro. O CEP é comparado com `equals`.
3. Candidatos: `Candidato`, `Presidente` ou `Governador`, ligados ao `Partido` e à `Localidade` já criados nesta carga (os mesmos objetos, não cópias). Número repetido, código de partido ausente ou CEP ausente é erro. Patrimônio que não seja número é erro.

Linha em branco é ignorada. Qualquer outra linha com quantidade de campos errada, tipo desconhecido ou número inválido invalida a carga inteira.

Arquivos vazios são válidos: o sistema fica sem partidos, sem localidades e sem candidatos.

## Mensagens

- Sucesso: `Dados carregados com sucesso.`
- Qualquer problema: `Erro ao carregar os dados.`

Nesse erro, nenhum `substituir*` é chamado. Partidos, localidades e candidatos que já estavam no `Sistema` permanecem.

## Critérios de aceite

- Carregar o que a spec 02 gravou devolve os mesmos partidos, localidades e candidatos, com `Presidente` e `Governador` no tipo certo e apontando para o partido e a localidade recriados.
- Nome inválido, arquivo faltando ou linha quebrada devolve `Erro ao carregar os dados.` e a memória não muda.
- O nome é pedido uma vez só.
- Três arquivos vazios deixam o sistema vazio e contam como sucesso.
