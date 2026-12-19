# UniLibrary360

Applicazione Java per gestire una biblioteca universitaria: catalogo dei libri, prestiti, prenotazioni e sanzioni.

Progetto del corso di **Ingegneria del Software**, Università degli Studi di Bergamo, A.A. 2026/2027.

## Il team

| Nome | Matricola | Si occupa di |
|---|---|---|
| Daniel Verzeroli | 1099658 | Architettura e codice principale |
| Lorenzo Raineri | 1099841 | Requisiti e diagrammi UML |
| Federico Raineri | 1099840 | Qualità, database e test |

## I documenti

| # | Documento | Dove si trova | Stato |
|---|---|---|---|
| 1 | Project Plan | [Project_Plan.pdf](documenti/01_ProjectPlan/Project_Plan.pdf) | v1.1 |
| 2 | Gestione del progetto | [02_GestioneProgetto](documenti/02_GestioneProgetto/) | da fare |
| 3 | Requisiti | [Requisiti.pdf](documenti/03_Requisiti/Requisiti.pdf) | v1.1 |
| 4 | Design | [Design.pdf](documenti/04_Design/Design.pdf) | v1.0 |
| 5 | Testing | [05_Testing](documenti/05_Testing/) | da fare |
| 6 | Maintenance | [06_Maintenance](documenti/06_Maintenance/) | da fare |

## I diagrammi UML

I diagrammi sono fatti con StarUML e stanno in due file separati:

- [UseCase_UniLibrary360.mdj](documenti/03_Requisiti/UseCase/UseCase_UniLibrary360.mdj): casi d'uso (Documento 3);
- [UniLibrary360.mdj](documenti/04_Design/UniLibrary360.mdj): tutti gli altri diagrammi (Documento 4).

Le immagini, per vederli senza aprire StarUML:

| Diagramma | Immagini |
|---|---|
| Casi d'uso | [Use Case Diagram](documenti/03_Requisiti/UseCase/UseCaseDiagram_UniLibrary360.png) |
| Architettura | [Package](documenti/04_Design/Architettura/PackageDiagram_UniLibrary360.png), [Component](documenti/04_Design/Architettura/ComponentDiagram_UniLibrary360.png) |
| Classi | [Dominio](documenti/04_Design/ClassDiagram/ClassDiagram_1_Dominio.png), [Servizi](documenti/04_Design/ClassDiagram/ClassDiagram_2_Servizi.png), [Persistenza](documenti/04_Design/ClassDiagram/ClassDiagram_3_Persistenza.png), [GUI](documenti/04_Design/ClassDiagram/ClassDiagram_4_GUI.png) |
| Attività | [Restituzione](documenti/04_Design/ActivityDiagram/Activity_Restituzione.png), [Controllo automatico](documenti/04_Design/ActivityDiagram/Activity_ControlloAutomatico.png) |
| Stati | [Copia](documenti/04_Design/StateMachine/StateMachine_Copia.png), [Prestito](documenti/04_Design/StateMachine/StateMachine_Prestito.png), [Prenotazione](documenti/04_Design/StateMachine/StateMachine_Prenotazione.png), [Utente](documenti/04_Design/StateMachine/StateMachine_Utente.png) |
| Sequenza | [Registrare prestito](documenti/04_Design/SequenceDiagram/Sequence_RegistrarePrestito.png), [Registrare restituzione](documenti/04_Design/SequenceDiagram/Sequence_RegistrareRestituzione.png), [Prenotare volume](documenti/04_Design/SequenceDiagram/Sequence_PrenotareVolume.png) |
| Comunicazione | [Rinnovare prestito](documenti/04_Design/CommunicationDiagram/Communication_RinnovarePrestito.png) |
| Timing | [Prestito in ritardo](documenti/04_Design/TimingDiagram/Timing_PrestitoInRitardo.png) |
| Database | [Schema del database](documenti/04_Design/Database/SchemaDatabase_UniLibrary360.png) |

## Il codice

Il progetto Java è in [`codice/UL360_UniLibrary`](codice/UL360_UniLibrary/).

**Tecnologie:** Java 17, Maven, interfaccia grafica Swing, database H2, test con JUnit 5 e JaCoCo, log con Log4j2.

**Come aprirlo in Eclipse:** *File > Import > Existing Maven Projects* e scegli la cartella `codice/UL360_UniLibrary`.

**Come compilarlo e testarlo** (servono JDK 17 e Maven):

```bash
cd codice/UL360_UniLibrary
mvn compile   # compila
mvn test      # esegue i test e crea il report di copertura in target/site/jacoco
```

**A che punto è:** ci sono tutte le classi del Class Diagram, ma per ora solo con le firme dei metodi (il codice vero arriva con la milestone M4). Sono già completi il database (`GestoreDatabase`, schema, dati di prova e 2 trigger) e i suoi 21 test.

### Come è organizzato

Il codice è diviso in strati, tutti sotto il package `it.unibg.ul360`:

| Package | Cosa contiene |
|---|---|
| `gui` | Le finestre dell'applicazione (Swing) |
| `servizi` | Le operazioni: prestiti, prenotazioni, catalogo, sanzioni, utenti, login |
| `dominio` | Le entità: libro, copia, utente, prestito, prenotazione, sanzione |
| `dominio.politica` | Le regole di prestito diverse per studenti e docenti |
| `persistenza` | Le interfacce per leggere e salvare i dati |
| `persistenza.jdbc` | Il collegamento al database H2 |
| `config` | La configurazione |

Design pattern usati: **Strategy** (regole di prestito), **Singleton** (connessione al database), **Repository/DAO** (accesso ai dati), **Template Method** (trigger del database). Sono spiegati nel Documento 4.

### Il database

Il database H2 si crea da solo al primo avvio, nel file `data/ul360.mv.db` (che non va su Git). Le tabelle sono in [schema.sql](codice/UL360_UniLibrary/src/main/resources/db/schema.sql), i dati di prova in [dati_esempio.sql](codice/UL360_UniLibrary/src/main/resources/db/dati_esempio.sql).

Utenti di prova, tutti con password `ul360`:

| Ruolo | Codice per il login |
|---|---|
| Bibliotecario | `B001` |
| Studenti | `1065001`, `1065002`, `1065003`, `1065004` |
| Docenti | `D0101`, `D0102` |

## Le tappe del progetto

| Milestone | Date | Obiettivo |
|---|---|---|
| M1 | 17–27/11/2026 | Avvio e Project Plan |
| M2 | 28/11–06/12/2026 | Requisiti |
| M3 | 07–20/12/2026 | Design UML |
| M4 | 21/12/2026–02/01/2027 | Codice principale e database |
| M5 | 03–09/01/2027 | Interfaccia grafica, test e consegna del codice |
| Esame | 14/01/2027 | Presentazione del progetto |

## Licenza

Licenza MIT: vedi [LICENSE](LICENSE).
