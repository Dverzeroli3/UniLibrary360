-- =============================================================================
-- UniLibrary360 - Dati di esempio (issue #20, M3)
-- Versione 1.0 - 16/12/2026
--
-- Caricati da GestoreDatabase.inizializzaSchema() solo se la tabella UTENTE e'
-- vuota (primo avvio), cosi' esiste almeno un bibliotecario per entrare.
-- Utili anche nei test JUnit e per la demo all'esame.
--
-- * Tutte le password sono "ul360": lo script le scrive in chiaro e H2 salva
--   il loro SHA-256 in esadecimale (stesso valore di MessageDigest in Java).
-- * Le date sono relative a CURRENT_DATE, quindi i dati restano coerenti con il
--   controllo automatico in qualunque giorno vengano caricati.
-- * Gli id non sono scritti a mano: le chiavi esterne si trovano con le chiavi
--   naturali (identificativo, ISBN, numero di inventario).
-- * I parametri usati sono i predefiniti PER del Documento 3 (studente 30 gg,
--   docente 60 gg, 0,50 euro al giorno, danneggiamento 15 euro, ritiro 3 gg).
--
-- Situazioni coperte (tutti gli stati di tutti gli enum):
--   Luca   (studente) prestito IN_CORSO + prestito CHIUSO in ritardo con
--          sanzione RITARDO PAGATA + prenotazione SODDISFATTA
--   Marco  (studente) prestito SCADUTO          -> bloccato (FUN.5)
--   Giulia (studente) prestito CHIUSO con copia danneggiata, sanzione
--          DANNEGGIAMENTO DA_PAGARE -> bloccata; prenotazione ANNULLATA
--   Sara   (studente) disattivata, nessun prestito aperto (AUT.3)
--   Paolo  (docente)  prestito IN_CORSO rinnovato una volta + prenotazione
--          COPIA_ASSEGNATA (copia da ritirare)
--   Anna   (docente)  prenotazione IN_CODA (volume senza copie disponibili)
--          + prenotazione DECADUTA
-- =============================================================================

-- ----------------------------------------------------------------- UTENTE ----
INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, CODICE_OPERATORE) VALUES
 ('BIBLIOTECARIO', 'Maria',  'Rossi', 'maria.rossi@ul360.example',  LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), 'B001');

INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, MATRICOLA, CORSO_DI_LAUREA, ATTIVO) VALUES
 ('STUDENTE', 'Luca',   'Bianchi', 'luca.bianchi@ul360.example',  LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), '1065001', 'Ingegneria Informatica', TRUE),
 ('STUDENTE', 'Marco',  'Neri',    'marco.neri@ul360.example',    LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), '1065002', 'Ingegneria Informatica', TRUE),
 ('STUDENTE', 'Giulia', 'Verdi',   'giulia.verdi@ul360.example',  LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), '1065003', 'Ingegneria Gestionale',  TRUE),
 ('STUDENTE', 'Sara',   'Galli',   'sara.galli@ul360.example',    LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), '1065004', 'Ingegneria Meccanica',   FALSE);

INSERT INTO UTENTE (TIPO, NOME, COGNOME, EMAIL, PASSWORD_HASH, CODICE_DOCENTE, DIPARTIMENTO) VALUES
 ('DOCENTE', 'Paolo', 'Ferri',   'paolo.ferri@ul360.example',  LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), 'D0101', 'Ingegneria Gestionale, dell''Informazione e della Produzione'),
 ('DOCENTE', 'Anna',  'Colombo', 'anna.colombo@ul360.example', LOWER(RAWTOHEX(HASH('SHA-256', 'ul360'))), 'D0102', 'Ingegneria e Scienze Applicate');

-- ----------------------------------------------------------------- VOLUME ----
INSERT INTO VOLUME (ISBN, TITOLO, AUTORI, EDITORE, ANNO_PUBBLICAZIONE, ARGOMENTO) VALUES
 ('9780133943030', 'Software Engineering', 'Ian Sommerville', 'Pearson', 2015, 'Ingegneria del software'),
 ('9780201633610', 'Design Patterns: Elements of Reusable Object-Oriented Software',
                   'Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides', 'Addison-Wesley', 1994, 'Design pattern'),
 ('9780321193681', 'UML Distilled', 'Martin Fowler', 'Addison-Wesley', 2003, 'UML'),
 ('9780134685991', 'Effective Java', 'Joshua Bloch', 'Addison-Wesley', 2018, 'Java'),
 ('9780132350884', 'Clean Code', 'Robert C. Martin', 'Prentice Hall', 2008, 'Programmazione'),
 ('9781259872976', 'Software Engineering: A Practitioner''s Approach', 'Roger S. Pressman, Bruce R. Maxim',
                   'McGraw-Hill', 2019, 'Ingegneria del software'),
 ('9780133056990', 'Fundamentals of Software Engineering', 'Carlo Ghezzi, Mehdi Jazayeri, Dino Mandrioli',
                   'Pearson', 2002, 'Ingegneria del software'),
 (NULL,            'Dispense di Ingegneria del Software', 'Docenti del corso', 'Universita'' degli Studi di Bergamo',
                   2026, 'Ingegneria del software');

-- ------------------------------------------------------------------ COPIA ----
-- (ISBN, inventario, collocazione, stato); la dispensa non ha ISBN
INSERT INTO COPIA (VOLUME_ID, NUMERO_INVENTARIO, COLLOCAZIONE, STATO)
SELECT V.ID, C.INV, C.COLL, C.STATO
FROM (VALUES
  ('9780133943030', 'INV-0001', 'ING-SW-01', 'DISPONIBILE'),
  ('9780133943030', 'INV-0002', 'ING-SW-01', 'DISPONIBILE'),
  ('9780133943030', 'INV-0003', 'ING-SW-01', 'IN_RIPARAZIONE'),
  ('9780201633610', 'INV-0004', 'ING-SW-02', 'IN_PRESTITO'),
  ('9780201633610', 'INV-0005', 'ING-SW-02', 'IN_PRESTITO'),
  ('9780321193681', 'INV-0006', 'ING-SW-03', 'DISPONIBILE'),
  ('9780134685991', 'INV-0007', 'INF-JAVA-01', 'DISPONIBILE'),
  ('9780134685991', 'INV-0008', 'INF-JAVA-01', 'DANNEGGIATA'),
  ('9780132350884', 'INV-0009', 'INF-PROG-01', 'ASSEGNATA'),
  ('9780132350884', 'INV-0010', 'INF-PROG-01', 'DISMESSA'),
  ('9781259872976', 'INV-0011', 'ING-SW-04', 'DISPONIBILE'),
  ('9781259872976', 'INV-0012', 'ING-SW-04', 'DISPONIBILE'),
  ('9780133056990', 'INV-0013', 'ING-SW-05', 'DISPONIBILE'),
  ('9780133056990', 'INV-0014', 'ING-SW-05', 'IN_PRESTITO')
) AS C(ISBN, INV, COLL, STATO)
JOIN VOLUME V ON V.ISBN = C.ISBN;

INSERT INTO COPIA (VOLUME_ID, NUMERO_INVENTARIO, COLLOCAZIONE, STATO)
SELECT ID, 'INV-0015', 'DISP-01', 'DISPONIBILE' FROM VOLUME WHERE TITOLO = 'Dispense di Ingegneria del Software'
UNION ALL
SELECT ID, 'INV-0016', 'DISP-01', 'DISPONIBILE' FROM VOLUME WHERE TITOLO = 'Dispense di Ingegneria del Software';

-- --------------------------------------------------------------- PRESTITO ----
-- (identificativo, inventario, inizio, scadenza, restituzione, rinnovi, stato)
-- giorni relativi a oggi
INSERT INTO PRESTITO (UTENTE_ID, COPIA_ID, DATA_INIZIO, DATA_SCADENZA, DATA_RESTITUZIONE, NUMERO_RINNOVI, STATO)
SELECT U.ID, C.ID,
       DATEADD('DAY', P.INIZIO, CURRENT_DATE),
       DATEADD('DAY', P.SCADENZA, CURRENT_DATE),
       CASE WHEN P.RESTITUZIONE IS NULL THEN NULL ELSE DATEADD('DAY', P.RESTITUZIONE, CURRENT_DATE) END,
       P.RINNOVI, P.STATO
FROM (VALUES
  -- Luca: in corso su Design Patterns (30 gg)
  ('1065001', 'INV-0004',  -10,  20, CAST(NULL AS INT), 0, 'IN_CORSO'),
  -- Luca: Sommerville restituito con 4 giorni di ritardo
  ('1065001', 'INV-0001', -100, -70, -66,               0, 'CHIUSO'),
  -- Marco: Design Patterns scaduto da 10 giorni
  ('1065002', 'INV-0005',  -40, -10, NULL,              0, 'SCADUTO'),
  -- Giulia: Effective Java restituito danneggiato, in tempo
  ('1065003', 'INV-0008',  -25,   5,  -3,               0, 'CHIUSO'),
  -- Paolo (docente, 60 gg): Ghezzi, rinnovato una volta (+60 gg)
  ('D0101',   'INV-0014',  -70,  50, NULL,              1, 'IN_CORSO')
) AS P(IDENT, INV, INIZIO, SCADENZA, RESTITUZIONE, RINNOVI, STATO)
JOIN UTENTE U ON U.IDENTIFICATIVO = P.IDENT
JOIN COPIA  C ON C.NUMERO_INVENTARIO = P.INV;

-- --------------------------------------------------------------- SANZIONE ----
-- Luca: ritardo 4 gg x 0,50 = 2,00 euro, pagata
INSERT INTO SANZIONE (UTENTE_ID, PRESTITO_ID, TIPO, IMPORTO, DATA_EMISSIONE, DATA_PAGAMENTO, STATO)
SELECT P.UTENTE_ID, P.ID, 'RITARDO', 2.00, P.DATA_RESTITUZIONE, DATEADD('DAY', -60, CURRENT_DATE), 'PAGATA'
FROM PRESTITO P JOIN COPIA C ON C.ID = P.COPIA_ID
WHERE C.NUMERO_INVENTARIO = 'INV-0001' AND P.STATO = 'CHIUSO';

-- Giulia: danneggiamento 15,00 euro (PER.9), da pagare
INSERT INTO SANZIONE (UTENTE_ID, PRESTITO_ID, TIPO, IMPORTO, DATA_EMISSIONE, STATO)
SELECT P.UTENTE_ID, P.ID, 'DANNEGGIAMENTO', 15.00, P.DATA_RESTITUZIONE, 'DA_PAGARE'
FROM PRESTITO P JOIN COPIA C ON C.ID = P.COPIA_ID
WHERE C.NUMERO_INVENTARIO = 'INV-0008' AND P.STATO = 'CHIUSO';

-- ----------------------------------------------------------- PRENOTAZIONE ----
-- Anna: in coda su Design Patterns (nessuna copia disponibile)
INSERT INTO PRENOTAZIONE (UTENTE_ID, VOLUME_ID, DATA_RICHIESTA, STATO)
SELECT U.ID, V.ID, DATEADD('DAY', -5, LOCALTIMESTAMP(0)), 'IN_CODA'
FROM UTENTE U, VOLUME V WHERE U.IDENTIFICATIVO = 'D0102' AND V.ISBN = '9780201633610';

-- Paolo: copia di Clean Code assegnata ieri, da ritirare entro oggi + 2 (PER.6 = 3 gg)
INSERT INTO PRENOTAZIONE (UTENTE_ID, VOLUME_ID, COPIA_ID, DATA_RICHIESTA, DATA_ASSEGNAZIONE, TERMINE_RITIRO, STATO)
SELECT U.ID, C.VOLUME_ID, C.ID, DATEADD('DAY', -12, LOCALTIMESTAMP(0)),
       DATEADD('DAY', -1, CURRENT_DATE), DATEADD('DAY', 2, CURRENT_DATE), 'COPIA_ASSEGNATA'
FROM UTENTE U, COPIA C WHERE U.IDENTIFICATIVO = 'D0101' AND C.NUMERO_INVENTARIO = 'INV-0009';

-- Luca: prenotazione di Sommerville soddisfatta dal prestito ora chiuso
INSERT INTO PRENOTAZIONE (UTENTE_ID, VOLUME_ID, COPIA_ID, DATA_RICHIESTA, DATA_ASSEGNAZIONE, TERMINE_RITIRO, STATO)
SELECT U.ID, C.VOLUME_ID, C.ID, DATEADD('DAY', -105, LOCALTIMESTAMP(0)),
       DATEADD('DAY', -101, CURRENT_DATE), DATEADD('DAY', -98, CURRENT_DATE), 'SODDISFATTA'
FROM UTENTE U, COPIA C WHERE U.IDENTIFICATIVO = '1065001' AND C.NUMERO_INVENTARIO = 'INV-0001';

-- Giulia: prenotazione di UML Distilled annullata dal bibliotecario
INSERT INTO PRENOTAZIONE (UTENTE_ID, VOLUME_ID, DATA_RICHIESTA, STATO, MOTIVO_ANNULLAMENTO)
SELECT U.ID, V.ID, DATEADD('DAY', -50, LOCALTIMESTAMP(0)), 'ANNULLATA', 'Richiesta dell''utente allo sportello'
FROM UTENTE U, VOLUME V WHERE U.IDENTIFICATIVO = '1065003' AND V.ISBN = '9780321193681';

-- Anna: prenotazione di Effective Java decaduta (copia non ritirata entro il termine)
INSERT INTO PRENOTAZIONE (UTENTE_ID, VOLUME_ID, COPIA_ID, DATA_RICHIESTA, DATA_ASSEGNAZIONE, TERMINE_RITIRO, STATO)
SELECT U.ID, C.VOLUME_ID, C.ID, DATEADD('DAY', -40, LOCALTIMESTAMP(0)),
       DATEADD('DAY', -35, CURRENT_DATE), DATEADD('DAY', -32, CURRENT_DATE), 'DECADUTA'
FROM UTENTE U, COPIA C WHERE U.IDENTIFICATIVO = 'D0102' AND C.NUMERO_INVENTARIO = 'INV-0007';
