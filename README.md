# UniLibrary360

Sistema software in Java per la gestione operativa di una biblioteca universitaria.

Progetto del corso di **Ingegneria del Software**, Università degli Studi di Bergamo, A.A. 2026/2027 

## Team di sviluppo

| Membro | Matricola | Ruolo principale |
|---|---|---|
| **Daniel Verzeroli** | 1099658 | Architettura e core applicativo |
| **Lorenzo Raineri** | 1099841 | Requisiti e modellazione UML |
| **Federico Raineri** | 1099840 | Qualità, persistenza e test |

## Tecnologie

- **Java 17**, progetto **Maven** importabile in Eclipse
- **H2** (database embedded) per la persistenza via JDBC
- **Swing** per l'interfaccia grafica
- **JUnit 5** per i test, **JaCoCo** per la copertura, **Log4j2** per il logging
- **StarUML** per i diagrammi UML (file `.mdj`)

## Struttura del repository

```
UniLibrary360/
├── documenti/
│   ├── 01_ProjectPlan/        Documento 1: Project Plan
│   ├── 02_GestioneProgetto/   Documento 2: gestione del progetto (in preparazione)
│   ├── 03_Requisiti/          Documento 3: Requisiti + Use Case Diagram (StarUML)
│   ├── 04_Design/             Documento 4: Design + modello UML (StarUML) e immagini dei diagrammi
│   ├── 05_Testing/            Documento 5: testing (in preparazione)
│   └── 06_Maintenance/        Documento 6: manutenzione (in preparazione)
└── codice/
    └── UL360_UniLibrary/      Progetto Eclipse/Maven (groupId it.unibg.ul360)
```

## Documentazione

| Documento | File | Stato |
|---|---|---|
| 1. Project Plan | [Project_Plan.pdf](documenti/01_ProjectPlan/Project_Plan.pdf) | v1.1 |
| 2. Gestione del progetto | [02_GestioneProgetto](documenti/02_GestioneProgetto/) | in preparazione |
| 3. Requisiti e Software Quality | [Requisiti.pdf](documenti/03_Requisiti/Requisiti.pdf) | v1.0 |
| 4. Software Design | [Design.pdf](documenti/04_Design/Design.pdf) | v0.3, in lavorazione |
| 5. Testing | [05_Testing](documenti/05_Testing/) | in preparazione |
| 6. Maintenance | [06_Maintenance](documenti/06_Maintenance/) | in preparazione |

### Diagrammi UML

I modelli StarUML sono due, tenuti separati:

- [UseCase_UniLibrary360.mdj](documenti/03_Requisiti/UseCase/UseCase_UniLibrary360.mdj): casi d'uso (Documento 3)
- [UniLibrary360.mdj](documenti/04_Design/UniLibrary360.mdj): Class, Package, Component, Activity e State Machine Diagram (Documento 4)

Immagini dei diagrammi:

- **Use Case**: [UseCaseDiagram_UniLibrary360.png](documenti/03_Requisiti/UseCase/UseCaseDiagram_UniLibrary360.png)
- **Architettura**: [Package Diagram](documenti/04_Design/Architettura/PackageDiagram_UniLibrary360.png) (vista dei moduli), [Component Diagram](documenti/04_Design/Architettura/ComponentDiagram_UniLibrary360.png) (vista a componenti e connettori)
- **Class Diagram**: [Dominio](documenti/04_Design/ClassDiagram/ClassDiagram_1_Dominio.png), [Servizi](documenti/04_Design/ClassDiagram/ClassDiagram_2_Servizi.png), [Persistenza](documenti/04_Design/ClassDiagram/ClassDiagram_3_Persistenza.png), [GUI](documenti/04_Design/ClassDiagram/ClassDiagram_4_GUI.png)
- **Activity Diagram**: [Restituzione](documenti/04_Design/ActivityDiagram/Activity_Restituzione.png), [Controllo automatico](documenti/04_Design/ActivityDiagram/Activity_ControlloAutomatico.png)
- **State Machine**: [Copia](documenti/04_Design/StateMachine/StateMachine_Copia.png), [Prestito](documenti/04_Design/StateMachine/StateMachine_Prestito.png), [Prenotazione](documenti/04_Design/StateMachine/StateMachine_Prenotazione.png), [Utente](documenti/04_Design/StateMachine/StateMachine_Utente.png)

## Architettura

Architettura a strati, con i package sotto `it.unibg.ul360`:

| Package | Contenuto |
|---|---|
| `gui` | Finestra principale e pannelli Swing (login, catalogo, area personale, sportello, gestione catalogo e utenti) |
| `servizi` | Logica applicativa: autenticazione, catalogo, prestiti, prenotazioni, sanzioni, utenti, controllo automatico |
| `dominio` | Entità (Volume, Copia, Utente, Prestito, Prenotazione, Sanzione…) ed enum di stato |
| `dominio.politica` | Politiche di prestito per Studente e Docente (pattern **Strategy**) |
| `persistenza` | Interfacce Repository (pattern **Repository/DAO**) |
| `persistenza.jdbc` | Implementazioni JDBC su H2 e `GestoreDatabase` (pattern **Singleton**) |
| `config` | Configurazione dell'applicazione |

## Codice

Il codice è in [`codice/UL360_UniLibrary`](codice/UL360_UniLibrary/). Al momento contiene lo **scheletro delle 49 classi** generato dal Class Diagram: firme e Javadoc sono presenti, i corpi dei metodi saranno implementati nella milestone M4.

Per compilare (serve JDK 17 e Maven):

```bash
cd codice/UL360_UniLibrary
mvn compile        # compilazione
mvn test           # test JUnit 5 + report JaCoCo in target/site/jacoco
```

In Eclipse: *File > Import > Existing Maven Projects* e selezionare `codice/UL360_UniLibrary`.

## Milestone

| Milestone | Periodo | Contenuto |
|---|---|---|
| M1 | 17–27/11/2026 | Avvio e Project Plan |
| M2 | 28/11–06/12/2026 | Requisiti (Documento 3) |
| M3 | 07–20/12/2026 | Design UML (Documento 4) |
| M4 | 21/12/2026–02/01/2027 | Implementazione core e database |
| M5 | 03–09/01/2027 | Interfaccia grafica, test e code freeze |
| Esame | 14/01/2027 | Consegna e discussione |


## Licenza

Distribuito con licenza MIT: vedi [LICENSE](LICENSE).
