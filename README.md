<div align="center">

# 📚 UniLibrary360

**Sistema per la gestione di una biblioteca universitaria: catalogo, prestiti, prenotazioni e sanzioni**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1?style=for-the-badge)
![H2](https://img.shields.io/badge/H2-Embedded-0000BB?style=for-the-badge)
![JUnit5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![StarUML](https://img.shields.io/badge/UML-StarUML%20v5-6D4C9F?style=for-the-badge)

Progetto per il corso di **Ingegneria del Software**, **Anno Accademico 2026/2027**  
**Docenti:** Prof. Angelo Gargantini · Prof.ssa Silvia Bonfanti  
**Università degli Studi di Bergamo**

</div>

---

## 📑 Indice

* [Panoramica del Progetto](#-panoramica-del-progetto)
* [Funzionalità Principali](#-funzionalità-principali)
* [Architettura e Design Pattern](#-architettura-e-design-pattern)
* [Struttura del Repository](#-struttura-del-repository)
* [Indice della Documentazione](#-indice-della-documentazione)
* [Tecnologie e Strumenti Utilizzati](#-tecnologie-e-strumenti-utilizzati)
* [Guida alla Compilazione ed Esecuzione](#-guida-alla-compilazione-ed-esecuzione)
* [Credenziali Demo](#-credenziali-demo)
* [Il Team di Sviluppo](#-il-team-di-sviluppo)

---

## 🎯 Panoramica del Progetto

**UniLibrary360** è un'applicazione desktop in **Java** che gestisce una biblioteca universitaria: il catalogo dei volumi e delle loro copie fisiche, gli utenti (**studenti**, **docenti** e **bibliotecari**), i prestiti con i rinnovi, le code di prenotazione, le sanzioni per ritardo o danneggiamento e i controlli automatici giornalieri.

Il sistema è **stand-alone**: usa un database **H2 embedded** che si crea da solo al primo avvio, quindi non serve installare nessun DBMS esterno.

> **Stato attuale (milestone M3):** requisiti e design sono completi. Il codice contiene tutte le classi del Class Diagram con le firme dei metodi; il database (schema, trigger, dati di prova) e i suoi test sono già funzionanti. La logica applicativa e l'interfaccia grafica arrivano con le milestone M4 e M5.

---

## ✨ Funzionalità Principali

* **Catalogo e ricerca:** ricerca dei volumi per titolo, autore, ISBN, editore o argomento, con scheda del volume e disponibilità di ogni copia.
* **Prestiti e restituzioni allo sportello:** il bibliotecario registra un prestito in 3 passi (cerca utente, inserisce l'inventario, conferma); alla restituzione il sistema chiude il prestito, calcola l'eventuale ritardo e registra i danni alla copia.
* **Regole diverse per Studenti e Docenti (`Strategy`):** numero di prestiti contemporanei, durata del prestito, rinnovi e prenotazioni cambiano in base al tipo di utente (es. 3 prestiti da 30 giorni per uno studente, 10 da 60 giorni per un docente).
* **Code di prenotazione:** se non ci sono copie disponibili l'utente si mette in coda; la copia restituita viene assegnata al primo in coda, che ha 3 giorni per ritirarla.
* **Sanzioni e blocco:** 0,50 € per ogni giorno di ritardo (massimo 20 € per prestito) e sanzione per copia danneggiata; finché non paga, l'utente è bloccato per nuovi prestiti e prenotazioni.
* **Area personale:** ogni utente vede i propri prestiti, le prenotazioni con la posizione in coda, le sanzioni e gli avvisi (prestiti in scadenza, copie da ritirare).
* **Controlli automatici giornalieri:** il sistema segna i prestiti scaduti e fa decadere le prenotazioni non ritirate in tempo, passando la copia al successivo in coda.

---

## 🏛 Architettura e Design Pattern

Il sistema è un unico progetto Maven organizzato con un'architettura **a strati**, con i package sotto `it.unibg.ul360`:

```mermaid
flowchart LR
    GUI["gui<br/>(finestre e pannelli Swing)"]
    SERV["servizi<br/>(prestiti, prenotazioni, sanzioni,<br/>catalogo, utenti, login, controlli)"]
    DOM["dominio + dominio.politica<br/>(entità, stati, politiche di prestito)"]
    REPO["persistenza<br/>(interfacce Repository)"]
    JDBC["persistenza.jdbc<br/>(JDBC, GestoreDatabase, trigger)"]
    H2[("data/ul360.mv.db<br/>H2 embedded")]

    GUI --> SERV
    SERV --> DOM
    SERV --> REPO
    JDBC -. "implementa" .-> REPO
    JDBC --> DOM
    JDBC --> H2
```

La classe `App` fa da punto di avvio: carica la configurazione (`config`), apre il database, crea repository e servizi e avvia l'interfaccia grafica.

* **Design Pattern applicati:**
  * **Strategy:** `PoliticaPrestito` (`PoliticaStudente`, `PoliticaDocente`), le regole di prestito per tipo di utente
  * **Singleton:** `GestoreDatabase`, un'unica connessione al database H2
  * **Repository / DAO:** interfacce in `persistenza` (`VolumeRepository`, `PrestitoRepository`, …) e implementazioni JDBC in `persistenza.jdbc`
  * **Template Method:** i trigger H2 `UnicoPrestitoApertoTrigger` e `StoricoProtettoTrigger`

Tutti i diagrammi UML e le scelte di design sono spiegati nel [Documento 4](documenti/04_Design/Design.pdf).

---

## 📂 Struttura del Repository

Il repository separa la documentazione dal codice sorgente:

* **`README.md`**: presentazione del progetto, guida all'avvio e indice generale
* **`LICENSE`**: licenza MIT
* **`.gitignore`**: esclude i file generati (`target/`, `bin/`, `*.class`, database H2 `*.mv.db`, log) e i metadati locali dell'IDE, mantenendo committati `.project` e `.classpath`
* **`documenti/`**: documentazione e modelli UML
  * `01_ProjectPlan/`: `Project_Plan.pdf`
  * `02_GestioneProgetto/`: Documento 2 (in preparazione)
  * `03_Requisiti/`: `Requisiti.pdf` e, in `UseCase/`, il modello StarUML dei casi d'uso con la sua immagine
  * `04_Design/`: `Design.pdf`, il modello StarUML `UniLibrary360.mdj` e le immagini dei diagrammi, una cartella per tipo (`Architettura/`, `ClassDiagram/`, `ActivityDiagram/`, `StateMachine/`, `SequenceDiagram/`, `CommunicationDiagram/`, `TimingDiagram/`, `Database/`)
  * `05_Testing/`: Documento 5 (in preparazione)
  * `06_Maintenance/`: Documento 6 (in preparazione)
* **`codice/`**: progetto Eclipse / Maven
  * `UL360_UniLibrary/`: sorgenti in `src/main/java`, script del database in `src/main/resources/db`, test in `src/test/java`

---

## 📚 Indice della Documentazione

La documentazione è divisa nei **6 documenti** previsti dalle linee guida del corso, nella cartella `documenti/`:

* [**Documento 1: Project Plan**](documenti/01_ProjectPlan/Project_Plan.pdf) (v1.1)  
  *Contenuto:* i punti del Project Plan: modello di processo iterativo e incrementale ispirato a Scrum, organizzazione del team, standard, gestione dei rischi, staffing, milestone e strumenti.

* [**Documento 2: Gestione del Progetto**](documenti/02_GestioneProgetto/) (in preparazione)  
  *Contenuto:* ciclo di vita del software, configuration management (Git, branch, Pull Request, bacheca Kanban su GitHub Projects) e organizzazione del team.

* [**Documento 3: Requisiti e Software Quality**](documenti/03_Requisiti/Requisiti.pdf) (v1.1)  
  *Contenuto:* specifica in stile IEEE 830, elicitazione, 25 casi d'uso con [Use Case Diagram](documenti/03_Requisiti/UseCase/UseCaseDiagram_UniLibrary360.png), requisiti funzionali e non funzionali, macchine a stati e qualità del software.

* [**Documento 4: Software Design**](documenti/04_Design/Design.pdf) (v1.0)  
  *Contenuto:* modellazione UML con StarUML: viste architetturali ([Package](documenti/04_Design/Architettura/PackageDiagram_UniLibrary360.png) e [Component](documenti/04_Design/Architettura/ComponentDiagram_UniLibrary360.png)), [Class Diagram](documenti/04_Design/ClassDiagram/) e generazione del codice, [Activity](documenti/04_Design/ActivityDiagram/), [State Machine](documenti/04_Design/StateMachine/), [Sequence](documenti/04_Design/SequenceDiagram/), [Communication](documenti/04_Design/CommunicationDiagram/) e [Timing](documenti/04_Design/TimingDiagram/) Diagram, [schema del database](documenti/04_Design/Database/SchemaDatabase_UniLibrary360.png), design pattern, metriche (JDepend, CK, McCabe) e tracciabilità dei casi d'uso.

* [**Documento 5: Testing**](documenti/05_Testing/) (in preparazione)  
  *Contenuto:* strategia di test, test di unità e integrazione con JUnit 5 e copertura del codice con JaCoCo (obiettivo oltre il 75%).

* [**Documento 6: Maintenance**](documenti/06_Maintenance/) (in preparazione)  
  *Contenuto:* analisi statica del codice, refactoring e manutenzione.

---

## 🛠 Tecnologie e Strumenti Utilizzati

* **Linguaggio di Programmazione:** Java 17 (LTS)
* **Build Automation e Dipendenze:** Apache Maven
* **Interfaccia Grafica:** Java Swing
* **Database Embedded:** H2 2.3 tramite JDBC
* **Logging:** Log4j2
* **Unit & Integration Testing:** JUnit 5 (Jupiter), copertura con JaCoCo
* **IDE & Analisi Statica:** Eclipse IDE, SonarLint / PMD, JDepend
* **Modellazione UML:** StarUML v5 (anche per generare lo scheletro del codice dal Class Diagram)
* **Documentazione:** LaTeX
* **Version Control & Collaboration:** Git, GitHub (branch `docs/`, `feature/`, `fix/`, Pull Request con revisione, Issues, Milestone, Project Board Kanban)

---

## 🚀 Guida alla Compilazione ed Esecuzione

### Prerequisiti
* **Java Development Kit (JDK):** versione 17 o superiore
* **Apache Maven:** oppure M2E integrato in Eclipse
* **Eclipse IDE:** opzionale, per lavorare sul progetto

### 1. Importazione in Eclipse
*File → Import → Existing Maven Projects* e selezionare la cartella `codice/UL360_UniLibrary`.

### 2. Compilazione e Test (Maven)
Posizionarsi nella cartella del progetto Maven ed eseguire:

```bash
cd codice/UL360_UniLibrary
mvn clean test
```

Il report di copertura di JaCoCo viene creato in `target/site/jacoco/index.html`.

*(In Eclipse: tasto destro sul progetto → **Run As → Maven test**).*

### 3. Avvio dell'Applicazione
*Disponibile dalla milestone M4.* Da Eclipse: aprire `App.java` (package `it.unibg.ul360`) → tasto destro → **Run As → Java Application**.

> Al primo avvio il sistema crea il database H2 nel file `data/ul360.mv.db` (escluso da Git) e carica i dati di prova se il database è vuoto.

---

## 🔑 Credenziali Demo

Tutti gli account dei dati di prova ([dati_esempio.sql](codice/UL360_UniLibrary/src/main/resources/db/dati_esempio.sql)) usano la password **`ul360`**:

| Ruolo | Codice di accesso | Nome | Password |
| :--- | :--- | :--- | :--- |
| **Bibliotecario** | `B001` | Maria Rossi | `ul360` |
| **Studente** | `1065001` | Luca Bianchi | `ul360` |
| **Studente** | `1065002` | Marco Neri | `ul360` |
| **Studente** | `1065003` | Giulia Verdi | `ul360` |
| **Studente** (disattivato) | `1065004` | Sara Galli | `ul360` |
| **Docente** | `D0101` | Paolo Ferri | `ul360` |
| **Docente** | `D0102` | Anna Colombo | `ul360` |

> Lo studente `1065004` è disattivato apposta, per provare il rifiuto dell'accesso.

---

## 👥 Il Team di Sviluppo

| Ruolo | Nome e Cognome | Matricola | Account GitHub |
| :--- | :--- | :---: | :--- |
| **Architettura e Core Applicativo** | Verzeroli Daniel | `1099658` | [@Dverzeroli3](https://github.com/Dverzeroli3) |
| **Requisiti e Modellazione UML** | Raineri Lorenzo | `1099841` | [@LoreRai](https://github.com/LoreRai) |
| **Qualità, Persistenza e Test** | Raineri Federico | `1099840` | [@FedericoRaineri05](https://github.com/FedericoRaineri05) |

---

<div align="center">

Distribuito con licenza **MIT**: vedi [LICENSE](LICENSE).

</div>
