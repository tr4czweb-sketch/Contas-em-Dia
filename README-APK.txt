CONTAS EM DIA 3.1 — PROJETO ANDROID

O projeto contém o aplicativo em um WebView Android nativo. O APK precisa ser compilado com Android SDK/Gradle.

GERAR O APK PELO GITHUB (sem instalar ferramentas no computador):
1. Crie um repositório novo no GitHub.
2. Envie todos os arquivos desta pasta para a raiz do repositório.
3. Abra a aba Actions.
4. Escolha “Build Android APK” e clique em “Run workflow”.
5. Quando terminar, abra a execução e baixe o artefato “Contas-em-Dia-APK”.
6. Dentro dele estará app-debug.apk. Transfira para o Android e instale. O Android poderá pedir autorização para instalar apps desta origem.

COMPILAR LOCALMENTE:
- Android Studio / Android SDK instalado (API 35) e Java 17.
- Na pasta do projeto, execute: gradle assembleDebug
- APK: app/build/outputs/apk/debug/app-debug.apk

RECURRÊNCIA E PERÍODO:
- Não se repete, semanal, mensal ou anual.
- Ao escolher semanal, mensal ou anual, informe também a data final.
- O app cria as ocorrências na frequência escolhida até a data final, inclusive.
- Exemplo: início em 10/03 e final em 10/08 gera os lançamentos de março, abril, maio, junho, julho e agosto.
- Uma nova ocorrência vencida é criada automaticamente quando o app é aberto.
- Cada ocorrência tem seus próprios pagamentos e histórico.
- Contas antigas sem data final continuam sem limite, como antes.

DADOS:
- Armazenados localmente no aparelho; não há login nem sincronização em nuvem.
- Faça backups periódicos pelo menu do app.
