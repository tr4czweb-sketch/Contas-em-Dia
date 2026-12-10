<div align="center">

# Contas em Dia
**Organize valores a receber e a pagar, parcelas e recorrências em um só lugar.**

<img src="assets/Gemini_Generated_Image_5kr9nf5kr9nf5kr9.jpeg" alt="Contas em Dia - Visão geral" width="800">

Aplicativo Android focado em controle financeiro pessoal direto ao ponto.

</div>

---

## Sobre o projeto

O **Contas em Dia** é um aplicativo Android desenvolvido para organizar valores que outras pessoas devem a você e valores que você precisa pagar. O projeto reúne uma camada nativa Android (`MainActivity.java`) integrada a uma interface web (`assets/index.html`) e conta com fluxo automatizado de compilação de APK via GitHub Actions.

<div align="center">
  <img src="assets/Gemini_Generated_Image_5kr9nf5kr9nf5kr9%20(1).jpeg" alt="Tela Principal do Contas em Dia" width="340">
  <p><em>Tela principal — resumo mensal, lançamentos e ações rápidas</em></p>
</div>

---

## Principais funcionalidades

* **Controle de recebíveis e dívidas:** separação clara entre o que você tem a receber ("Me devem") e a pagar ("Eu devo")
* **Resumo financeiro:** visualização rápida de totais e saldo do período
* **Parcelamentos e recorrências:** acompanhamento de compras parceladas e compromissos recorrentes
* **Pesquisa e navegação mensal:** localização rápida de lançamentos e troca de mês
* **Build automatizado de APK:** compilação configurada no repositório via GitHub Actions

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
