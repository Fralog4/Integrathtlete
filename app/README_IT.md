# IntegrAthlete 🏋️‍♂️💊

**IntegrAthlete** è una moderna applicazione Android progettata per suggerire i migliori integratori sportivi su misura per il tuo profilo specifico (Sport, Frequenza, Dati Fisici).

[🇺🇸 Read in English](README.md)

## 🌟 Funzionalità Chiave

### 👤 Esperienza Personalizzata
- **Onboarding Intelligente**: Definisci il tuo Sport, Frequenza di Allenamento, Peso e Altezza per ottenere raccomandazioni su misura.
- **Suggerimenti Dinamici**: La scheda "Home" filtra gli integratori rilevanti per la tua attività principale.

### 📚 Knowledge Base Completa
- **Enciclopedia degli Integratori**: Descrizioni dettagliate, studi scientifici e forme raccomandate per molti integratori.
- **Integrazione Prodotti**: Visualizza prodotti commerciali raccomandati e prezzi in tempo reale (via Backend).

### ⚙️ Funzionalità Avanzate
- **Preferiti**: Salva i tuoi integratori preferiti per un accesso rapido (I valori persistono al riavvio).
- **Offline-First**: Sfoglia il database anche senza connessione internet.
- **Sync**: Aggiorna automaticamente i contenuti da un server remoto quando online.
- **Multi-Lingua**: Completamente localizzato in **Inglese** e **Italiano**.
- **Dark Mode**: Si adatta perfettamente al tema del tuo sistema.

---

## 📖 Guida Utente Passo-Passo

### 1. Installazione & Configurazione
1. **Clona la Repository**:
   ```bash
   git clone https://github.com/yourusername/integrathlete.git
   ```
2. **Apri in Android Studio**: Assicurati di avere l'ultima versione (Ladybug o successiva raccomandata).
3. **Compila il Progetto**: Attendi il completamento della sincronizzazione Gradle.
4. **Configurazione Backend (Opzionale)**:
   - Assicurati che il tuo microservizio backend sia in esecuzione sulla porta `8080`.
   - Se esegui su un dispositivo reale, cambia `BASE_URL` in `NetworkModule.kt` con l'IP locale del tuo PC.
   - URL predefinito Emulatore: `http://10.0.2.2:8080/`.

### 2. Primo Avvio (Onboarding)
- Avvia l'app. Vedrai un'introduzione a scorrimento.
- **Configurazione Profilo**:
  - Seleziona il tuo **Sport** (es. Crossfit, Calisthenics).
  - Inserisci **Peso** e **Altezza**. *La validazione è attiva: i pulsanti rimangono disabilitati finché gli input non sono validi.*
  - Clicca **Salva & Continua**.

### 3. Esplorare le Raccomandazioni
- **Scheda Suggerimenti**: Mostra integratori specifici per il tuo sport scelto.
- **Scheda Integratori**: Sfoglia l'elenco alfabetico completo di tutti gli integratori disponibili.
- **Vista Dettaglio**: L'implementazione di **Coil** ti permette di vedere immagini di alta qualità. Scorri verso il basso per vedere:
  - **Banner**: Immagine ad alta risoluzione.
  - **Descrizione & Forme**: Impara cosa prendere.
  - **Studi Scientifici**: Link cliccabili a pubblicazioni affidabili.
  - **Prodotti Raccomandati**: Elenco in tempo reale dei prodotti recuperati dal backend.

### 4. Gestione Preferiti
- Tocca l'**Icona Cuore** ❤️ nella schermata di dettaglio.
- Guarda il rimbalzo (Micro-animazione!).
- Vai alla **Scheda Preferiti** per vedere i tuoi elementi salvati.

### 5. Impostazioni
- Vai alla **Scheda Profilo**.
- **Modifica Profilo**: Cambia i tuoi dati per aggiornare le raccomandazioni.
- **Lingua**: Passa tra Italiano e Inglese.
- **Tema**: Attiva/Disattiva la Modalità Scura.

---

##  Manuale Tecnico & Endpoint

### Integrazione Backend
L'app utilizza **Retrofit** per comunicare con un microservizio.

| Metodo | Endpoint | Descrizione |
|:---|:---|:---|
| `GET` | `/supplements` | Recupera l'elenco principale degli integratori. Aggiorna il DB Room locale. |
| `GET` | `/supplements/{id}/products` | Recupera dati prodotto/prezzo in tempo reale per un integratore specifico. |

**Configurazione**:
- File: `com.app.integrathlete.di.NetworkModule`
- Base URL predefinito: `http://10.0.2.2:8080/`

### 🛠️ Tech Stack & Requisiti per lo Sviluppo
Per lavorare su questo progetto, hai bisogno di:

- **Lingua**: Kotlin 1.9+
- **SDK Minimo**: API 26 (Android 8.0)
- **SDK Target**: API 34 (Android 14)
- **Architettura**:
  - **MVVM** (Model-View-ViewModel)
  - **Repository Pattern** (Unica Fonte di Verità)
  - **Hilt** (Dependency Injection)
- **Librerie**:
  - **Jetpack Compose** (UI)
  - **Room** (Database Locale)
  - **Retrofit + Gson** (Networking)
  - **Coil** (Caricamento Immagini)
  - **Coroutines + Flow** (Concorrenza)

---

## 🚀 TODO / Roadmap

### 🧪 Quality Assurance
- [ ] **Unit Tests**: Aggiungi test JUnit per `SupplementViewModel` e `Repository`.
- [ ] **UI Tests**: Aggiungi test Espresso/Compose per i flussi critici.

---

**Sviluppato con ❤️ dal Team IntegrAthlete**
