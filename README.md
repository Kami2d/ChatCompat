# ChatCompat

Plugin de sistema de chat para Minecraft Spigot 1.20+.

## Funcionalidades

### Chat Local
- Mensagens enviadas com o chat padrão são visíveis apenas para jogadores dentro de um raio configurável (padrão: 15 blocos).

### Chat Global (`/g`)
- Comando para enviar mensagens para todos os jogadores online.
- Consome um item configurável (padrão: 1 Papel).

### Mensagem Privada (`/tell`)
- Comando para enviar mensagens privadas para outro jogador.
- Consome um item configurável (padrão: 1 Papel).
- Ao receber uma mensagem, um papagaio é spawnado perto do jogador alvo.
- Ao matar o papagaio, o jogador recebe um livro escrito com a mensagem.

### Comando Hat (`/hat`)
- Move o item da mão principal para a cabeça do jogador (como chapéu).

### Integração com LuckPerms
- Suporte a placeholders `{prefix}`, `{suffix}` e `{group}` nos formatos de mensagem.

### Outras Funcionalidades
- Opção de ocultar mensagens de entrada/saída de jogadores.
- Opção de ocultar notificações de conquistas de outros jogadores.

## Comandos

| Comando | Descrição |
|---------|-----------|
| `/g <mensagem>` | Envia uma mensagem global |
| `/tell <jogador> <mensagem>` | Envia uma mensagem privada |
| `/hat` | Equipa o item da mão como chapéu |

## Configuração

Veja `config.yml` para personalizar formatos, custos e outras opções.

## Requisitos

- Minecraft Spigot 1.20+
- Java 17+
- LuckPerms (opcional)

---

**Kame** - Todos os direitos reservados. Proibida a edição e distribuição do plugin.
