<div align="center">

# Contas em Dia

**Organize valores a receber e a pagar, parcelas e recorrências em um só lugar.**

Aplicativo Android para controle financeiro pessoal direto ao ponto.

<br>

<img src="assets/Gemini_Generated_Image_5kr9nf5kr9nf5kr9.jpeg" alt="Contas em Dia — Visão geral das telas" width="680">

</div>

---

## Sobre o projeto

O **Contas em Dia** ajuda você a acompanhar de forma simples o que outras pessoas devem a você e o que você precisa pagar no mês — incluindo compras parceladas, recorrências e saldo líquido.

Na arquitetura do projeto, uma camada nativa Android (`MainActivity.java`) carrega uma interface web embarcada (`assets/index.html`), com compilação automatizada de APK configurada via **GitHub Actions**.

<div align="center">
  <img src="assets/Gemini_Generated_Image_5kr9nf5kr9nf5kr9%20(1).jpeg" alt="Tela Principal — Contas em Dia" width="300">
  <br>
  <sub><em>Tela principal em tema escuro — resumo mensal, lançamentos e ações rápidas</em></sub>
</div>

---

## Funcionalidades

* **Me devem x Eu devo:** separação clara entre valores a receber e a pagar.
* **Resumo mensal:** leitura rápida de totais e saldo do período selecionado.
* **Parcelas e recorrências:** controle de compromissos parcelados e cobranças recorrentes.
* **Busca e navegação por mês:** localização ágil de lançamentos e troca de período.
* **Build de APK via CI:** geração automatizada de pacote Android no repositório.

---

## Estrutura do projeto

```text
contas-em-dia-android/
├── .github/workflows/
│   └── build-apk.yml              # Workflow de build do APK
├── app/
│   ├── build.gradle               # Configuração do módulo Android
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/
│       │   ├── index.html         # Interface e lógica da aplicação
│       │   ├── icon-192.png
│       │   └── icon-512.png
│       ├── java/br/com/contasemedia/app/
│       │   └── MainActivity.java
│       └── res/                   # Ícones (mipmap) e estilos
├── build.gradle
├── gradle.properties
├── settings.gradle
└── README-APK.txt
