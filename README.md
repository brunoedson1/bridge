# 🌉 Padrão Bridge – Relatórios Financeiros

Este projeto demonstra o uso do **padrão de projeto estrutural Bridge** em **Java**, aplicado ao contexto de **relatórios financeiros**.  
O objetivo é mostrar como **separar a abstração (tipo de relatório)** da **implementação (setor responsável pelo detalhamento)**, permitindo **combinações flexíveis e expansíveis** sem duplicar código.

---

## 🧱 O que é o padrão Bridge?

O **Bridge** é um **padrão estrutural** que **dissocia duas hierarquias**:  
- **A abstração**, que define a lógica de alto nível.  
- **A implementação**, que fornece os detalhes de execução.

Essa separação permite **variar ambas as partes independentemente**, evitando a explosão de subclasses e mantendo o código **limpo, flexível e fácil de manter**.

> ✅ Em vez de criar dezenas de subclasses para cada tipo de relatório e setor, o Bridge permite **combinar dinamicamente** ambos os aspectos em tempo de execução.

---

## 💼 Cenário: Relatórios e Setores Financeiros

Neste projeto, o Bridge é aplicado para combinar diferentes **tipos de relatórios** com **setores de detalhamento financeiro**.

### Tipos de Relatório (Abstração)
- 📘 **Anual**
- 📗 **Mensal**

### Setores de Detalhamento (Implementação)
- 💼 **Contábil**
- 🧾 **Fiscal**
- 💰 **Investimentos**

Assim, é possível gerar relatórios personalizados para cada combinação:
> Exemplo:  
> `Relatório Anual detalhado pelo setor Fiscal`  
> `Relatório Mensal detalhado pelo setor Contábil`

Sem a necessidade de criar uma classe separada para cada variação.
