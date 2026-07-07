# Note E2E Study List — UI Test Suite

Projeto de testes instrumentados para o app **Note E2E Study List**, um aplicativo Android de anotações com tela de lista e tela de criação/edição de notas.

O objetivo deste repositório é demonstrar a escrita de testes de UI para Android utilizando **UiAutomator2**, com foco em legibilidade, manutenibilidade e boas práticas de arquitetura de testes.

---

## 📱 Sobre o app testado

O **Note E2E Study List** é um app simples com duas telas:

- **Tela de lista** — exibe as notas criadas ou o estado vazio quando não há nenhuma
- **Tela de criação/edição** — permite criar uma nova nota ou editar uma existente

---

## 🧪 O que é testado


### Video

https://github.com/user-attachments/assets/84f02b26-4a5b-4b68-aeae-86d9792b2a90



| Cenário | Descrição |
|---|---|
| Estado vazio | Verifica que a mensagem e o ícone de estado vazio aparecem ao abrir o app sem notas |
| Título do app | Confirma que o título da tela principal está visível e correto |
| Adicionar nota | Cria uma nova nota e verifica que ela aparece na lista |
| Editar nota | Edita o título de uma nota existente e verifica que ela sobe para o topo da lista |
| Permissão de notificação | Lida automaticamente com o dialog de permissão do sistema (Android 13+) |

---

## 🏗️ Arquitetura dos testes

Os testes seguem o padrão **Page Object Model (POM)**, separando a localização de elementos da lógica de teste.

```
androidTest/
└── java/com/isaaclabs/notee2estudylist/
    ├── base/
    │   └── BaseUiTest.kt         # Setup, launch do app e tratamento de permissões
    ├── pages/
    │   ├── MainPage.kt           # Tela de lista de notas
    │   └── NotePage.kt           # Tela de criação e edição
    ├── TestConstants.kt          # ResourceIds, textos e timeouts centralizados
    └── NoteUiAutomatorTest.kt    # Casos de teste
```

### Por que Page Object Model?

Quando um `resourceId` muda no app, a correção acontece em um único lugar — dentro do Page Object — sem tocar nos arquivos de teste. Isso torna a suite resiliente a mudanças de UI e fácil de escalar.

---

## 🛠️ Stack

- **Linguagem:** Kotlin
- **Framework de testes:** UiAutomator2
- **Test Runner:** AndroidJUnitRunner
- **Padrão de arquitetura:** Page Object Model
- **Mínimo de API:** 21

---

## ▶️ Como executar

**Pré-requisitos:** Android Studio com um emulador rodando ou device conectado via USB com depuração ativada.

```bash
# Roda toda a suite
./gradlew connectedAndroidTest

# Roda um teste específico
./gradlew connectedAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=com.isaaclabs.notee2estudylist.NoteUiAutomatorTest#testAddNewNote
```

O relatório HTML fica disponível em:

```
app/build/reports/androidTests/connected/index.html
```

---

## 📂 Estrutura do projeto

```
app/src/
├── main/                         # Código do app
└── androidTest/                  # Suite de testes instrumentados
    └── java/com/isaaclabs/notee2estudylist/
        ├── base/BaseUiTest.kt
        ├── pages/
        │   ├── MainPage.kt
        │   └── NotePage.kt
        ├── TestConstants.kt
        └── NoteUiAutomatorTest.kt
```

---

## 👤 Autor

**Isaac Willian** — Senior Android Engineer  
[GitHub](https://github.com/IsaacWillian) · [Google Play](https://play.google.com/store/apps/developer?id=IsaacWillian+Labs)
