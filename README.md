<div align="center">Contas em Dia
Organize suas dívidas, parcelas e pagamentos em um só lugar.



</div>Sobre o projeto
O Contas em Dia é um aplicativo Android para organizar valores que outras pessoas devem a você e valores que você precisa pagar. O projeto foi desenvolvido a partir das ideias, decisões e necessidades definidas pelo criador, com apoio do ChatGPT durante o planejamento, implementação e revisão do código.

O objetivo é oferecer uma forma simples e direta de acompanhar dívidas, pagamentos, parcelamentos e recorrências.
Prévia visual do aplicativo
As imagens abaixo são representações visuais feitas em Mermaid, diretamente no README. Elas ilustram a organização e os elementos da interface final; não são capturas de tela reais do aplicativo.
Tela principal — tema AMOLED
```mermaid
flowchart TB
    subgraph APP["CONTAS EM DIA · TELA PRINCIPAL"]
        direction TB
        TOP["☰  Contas em Dia                         ⚙"]
        SEARCH["⌕  Pesquisar dívida..."]
        MONTH["DEZEMBRO DE 2026  ▾"]
        subgraph SUMMARY["RESUMO"]
            direction LR
            RECEIVE["ME DEVEM<br/>R$ 1.250,00"]
            PAY["EU DEVO<br/>R$ 450,00"]
        end
        NET["SALDO LÍQUIDO<br/>R$ 800,00"]
        TITLE["DÍVIDAS DO MÊS"]
        DEBT1["João · R$ 150,00<br/>A receber"]
        DEBT2["Internet · R$ 99,90<br/>A pagar"]
        FUTURE["PARCELAS FUTURAS<br/>Celular · 3 parcelas restantes"]
        ACTIONS["＋ Me devem                         ＋ Eu devo"]
        TOP --> SEARCH --> MONTH --> SUMMARY
        SUMMARY --> NET --> TITLE --> DEBT1 --> DEBT2 --> FUTURE --> ACTIONS
    end

    classDef dark fill:#101010,stroke:#444,color:#fff
    classDef accent fill:#171717,stroke:#777,color:#fff
    class TOP,SEARCH,MONTH,NET,TITLE,DEBT1,DEBT2,FUTURE,ACTIONS dark
    class RECEIVE,PAY accent
    style APP fill:#000,stroke:#777,color:#fff
    style SUMMARY fill:#080808,stroke:#555,color:#fff
```
Organização de pagamentos e parcelas
```mermaid
flowchart TB
    subgraph DETAILS["DETALHES DE UMA DÍVIDA"]
        direction TB
        NAME["Compra parcelada"]
        TOTAL["Valor total · R$ 600,00"]
        PROGRESS["Parcelas · 2 de 6 pagas"]
        subgraph INSTALLMENTS["PARCELAS"]
            direction LR
            P1["01 · Paga"]
            P2["02 · Paga"]
            P3["03 · Pendente"]
            P4["04 · Pendente"]
        end
        HISTORY["HISTÓRICO DE PAGAMENTOS<br/>Datas e valores registrados"]
        NAME --> TOTAL --> PROGRESS --> INSTALLMENTS --> HISTORY
    end
    style DETAILS fill:#000,stroke:#777,color:#fff
    style INSTALLMENTS fill:#080808,stroke:#555,color:#fff
    classDef item fill:#101010,stroke:#555,color:#fff
    class NAME,TOTAL,PROGRESS,P1,P2,P3,P4,HISTORY item
```
Os nomes e valores apresentados nas prévias são apenas exemplos ilustrativos.

Funcionalidades
- Me devem e Eu devo: mantenha separados os valores a receber e a pagar.
- Pagamentos parciais ou completos: registre pagamentos e acompanhe o que ainda falta.
- Histórico: consulte os pagamentos realizados e suas datas.
- Parcelamentos: organize dívidas com quantidade definida de parcelas.
- Recorrências: acompanhe compromissos semanais, mensais ou anuais.
- Parcelas futuras: visualize separadamente os compromissos dos próximos meses.
- Organização mensal: consulte as dívidas de cada mês.
- Pesquisa: encontre lançamentos com mais facilidade.
- Saldo líquido opcional: escolha se deseja exibir o saldo líquido.
- Preferências de exibição: ative ou desative os resumos “Me devem”, “Eu devo” e as movimentações recentes.
- Backup e restauração: ferramentas para guardar e recuperar os dados do aplicativo.
Histórico de versões
O projeto passou por diversas etapas de desenvolvimento e refinamento. Os marcos de versão registrados são:
```mermaid
flowchart LR
    V52["5.2"] --> V521["5.2.1"] --> V522["5.2.2"] --> V53["5.3"]
    V53 --> V54["5.4"] --> V55["5.5"] --> V56["5.6"] --> V57["5.7"]
    classDef version fill:#171717,stroke:#777,color:#fff
    class V52,V521,V522,V53,V54,V55,V56,V57 version
```
São 8 marcos de versão identificados nessa sequência. Esse número representa versões registradas, não a quantidade total de alterações ou solicitações feitas durante o desenvolvimento.
Tecnologias
- HTML
- CSS
- JavaScript
- Android
Desenvolvimento e créditos
- Criação e direção do projeto: usuário/criador do Contas em Dia.
- Apoio técnico: ChatGPT, utilizado como ferramenta de apoio no planejamento, desenvolvimento e revisão do código.
O aplicativo é um projeto independente e não é um produto oficial nem possui vínculo institucional com a OpenAI.
<div align="center">Contas em Dia · Android · Versão 5.7
</div>
