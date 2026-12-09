CONTAS EM DIA 3.0 — PROJETO ANDROID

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

RECURRÊNCIA:
- Não se repete, semanal, mensal ou anual.
- Uma nova ocorrência é criada automaticamente quando sua data chega e o app é aberto.
- Cada ocorrência tem seus próprios pagamentos e histórico.
- A primeira conta é registrada na data inicial informada.

DADOS:
- Armazenados localmente no aparelho; não há login nem sincronização em nuvem.
- Faça backups periódicos pelo menu do app.
