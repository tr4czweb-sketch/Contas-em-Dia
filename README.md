<div align="center">

# Contas em Dia

**Organize valores a receber e a pagar, parcelas e recorrências em um só lugar.**

Aplicativo Android focado em controle financeiro pessoal direto ao ponto.

</div>

---

## Sobre o projeto

O **Contas em Dia** foi criado para facilitar o acompanhamento do que outras pessoas devem a você e do que você precisa pagar no dia a dia — incluindo compras parceladas, cobranças recorrentes e visão mensal.

O projeto reúne uma camada nativa Android (`MainActivity.java`) integrada a uma interface em `assets/index.html` e conta com fluxo automatizado de compilação de APK via GitHub Actions.

---

## Principais funcionalidades

- **Controle de quem deve e quem você deve:** separe rapidamente valores a receber e a pagar.
- **Parcelamentos e recorrências:** acompanhe compromissos mensais e parcelas futuras sem perder o controle.
- **Visão por mês e pesquisa:** filtre períodos e localize lançamentos com facilidade.
- **Build automatizado de APK:** geração de pacotes Android configurada no repositório.

---

## Estrutura do projeto

```text
contas-em-dia-android/
├── .github/workflows/
│   └── build-apk.yml          # Workflow para gerar o APK
├── app/
│   ├── build.gradle           # Configuração do módulo Android
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/
│       │   ├── index.html     # Interface e lógica principal da aplicação
│       │   ├── icon-192.png
│       │   └── icon-512.png
│       ├── java/br/com/contasemedia/app/
│       │   └── MainActivity.java
│       └── res/               # Ícones (mipmap) e estilos
├── build.gradle
├── gradle.properties
├── settings.gradle
└── README-APK.txt
