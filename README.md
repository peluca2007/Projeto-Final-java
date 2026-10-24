# Sistema de Mesas de RPG

Aplicação de console em Java para organizar mesas de RPG de mesa: mestres criam mesas e reservam salas por dia e horário, jogadores consultam as mesas e um administrador gerencia os cadastros. Os dados ficam em memória durante a execução.

## Funcionalidades

- Login por CPF e senha, com menus diferentes para Mestre, Jogador e Administrador
- Cadastro de novos usuários (Mestre ou Jogador), com bloqueio de CPF duplicado via exceção própria (`CpfException`)
- Painel do Mestre:
  - criar mesa informando sistema, máximo de jogadores, idade mínima, dia da semana e horário
  - listar apenas as salas livres naquele dia e horário e reservar a escolhida
  - definir quem paga a reserva (mestre ou jogadores)
  - gerenciar as próprias mesas: adicionar/remover jogadores, ver participantes, excluir mesa
- Painel do Jogador: ver todas as mesas e os jogadores de uma mesa
- Painel do Administrador: relatórios de pessoas e mesas, editar/excluir pessoas e mesas, criar novos administradores
- Regras de negócio na mesa: limite de jogadores, idade mínima e jogador repetido (`DominioException`)
- Controle de ocupação das salas por dia da semana, das 08:00 às 03:00 do dia seguinte
- Dados iniciais de exemplo (salas, mestres, jogadores, administrador e duas mesas)

## Conceitos de POO aplicados

Herança (`Pessoa` abstrata com `Mestre`, `Jogador` e `Administrador`), polimorfismo (`exibirDetalhes`), interface (`IRelatorio`), sobrecarga de construtores, exceções personalizadas, encapsulamento e uso de `EnumMap` com `DayOfWeek`.

## Diagrama de classes

![Diagrama de classes](diagrama%20pooo%201.0.png)

Observação: no diagrama a classe principal aparece com o nome antigo `TstRpg`; no código ela se chama `Principal`.

## Tecnologias

- Java (sem dependências externas, apenas a biblioteca padrão)

## Como rodar

Na raiz do repositório:

```bash
javac -d out *.java
java -cp out Principal
```

Usuários de exemplo para testar (CPF / senha):

| Perfil        | CPF | Senha    |
|---------------|-----|----------|
| Mestre        | 101 | anel     |
| Jogador       | 111 | condado  |
| Administrador | 999 | admin123 |

## Contexto

Projeto final da disciplina de Programação Orientada a Objetos da faculdade.
