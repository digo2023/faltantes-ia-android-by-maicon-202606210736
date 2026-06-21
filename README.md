# Faltantes IA — Android Nativo By Maicon

Aplicativo Android nativo para conferência inteligente de proteínas faltantes.

## Funções principais

- Abrir PDF Analítico pelo seletor do Android.
- Abrir PDF de Ordem de Compra pelo seletor do Android.
- Escolher pasta para salvar relatórios.
- Motor IA local/offline de conferência:
  - cruza Analítico x OC;
  - identifica proteínas faltantes;
  - bloqueia ovos e queijo ralado;
  - calcula confiança da recomendação;
  - aprende com a revisão manual do usuário via SQLite.
- Tela de revisão manual antes do relatório final.
- Checkboxes para selecionar somente os faltantes que devem entrar no PDF final.
- Botão para baixar relatório revisado.
- Relatório final em PDF no padrão visual de itens faltantes.
- Excel e resumo TXT para WhatsApp.
- Banco local de histórico, aprendizado e notificações.
- Alertas diários às 06:00 e 16:00.
- Fallback de salvamento em Downloads/FaltantesIA.

## Segurança operacional

O app não força equivalências perigosas. Quando o item não bate por código ou nome exato, ele entra como faltante para revisão manual. A decisão final é feita pelo usuário antes de baixar o relatório revisado.

## Build

O APK é gerado pelo GitHub Actions em:

Actions > Build APK Android Nativo - Faltantes IA > Run workflow

Artifact:

Faltantes-IA-APK-Nativo
