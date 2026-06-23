# Training Spring Mvc Template



# Spring MVC Template Application (mvcTemplate)

Applicazione didattica basata su Spring MVC e Thymeleaf, configurata interamente in Java (Java-based configuration) senza l'utilizzo di file XML. Il progetto dimostra la gestione degli Scope di Spring (Singleton e SessionScope), l'instradamento delle richieste tramite Forward e Redirect, e il controllo della concorrenza in ambiente Multi-Thread.


---

## Esecuzione da Eclipse IDE

1. Importazione: Apri Eclipse e seleziona File -> Import -> Existing Maven Projects. Scegli la cartella radice del progetto.
2. Compilazione e Test: Fai tasto destro sul progetto, seleziona Run As -> Maven clean e successivamente Run As -> Maven test per verificare la suite di test JUnit 5
3. Avvio del Server:
   * Configura Apache Tomcat 11 all'interno di Eclipse nella vista Servers.
   * Fai tasto destro sul progetto -> Run As -> Run on Server.
   * Seleziona il server Tomcat 11 e premi Finish.


---

## Generazione e Deploy del file WAR (Tomcat Standalone)

Il progetto è configurato per generare un pacchetto di distribuzione di tipo .war.

### 1. Creazione del pacchetto:
Apri il terminale nella cartella radice del progetto (dove risiede il file pom.xml) ed esegui il comando: mvn clean package

Al termine del processo, all'interno della cartella /target, verrà generato il file mvcTemplate.war.

### 2. Deploy su Tomcat Standalone:
1. Copia il file mvcTemplate.war appena generato nella cartella /target.
2. Incollalo all'interno della cartella webapps/ della tua installazione standalone di Apache Tomcat.
3. Avvia Tomcat eseguendo lo script startup.sh (Linux/Mac) o startup.bat (Windows) presente nella cartella bin/.
4. Tomcat esploderà automaticamente il file war appena inserito. L'applicazione sarà raggiungibile all'URL: http://localhost:8080/mvcTemplate/inserisciOra.html

---

## Note di Architettura Implementativa

* Gestione Concorrenza: I servizi ContatoreGlobaleService (Singleton) e ContatoreSessione (SessionScope) utilizzano metodi contrassegnati dalla parola chiave synchronized per garantire la mutua esclusione e l'assoluta consistenza dei dati in scenari ad alto traffico concorrente.
* Flussi di Navigazione:
  * Redirect (302 Found): Utilizzato per reindirizzare le richieste in fascia diurna, forzando una nuova chiamata GET pulita lato client.
  * Forward: Utilizzato internamente al server per inoltrare le richieste in fascia serale verso il BuonaseraController, mantenendo intatto il metodo HTTP originario ed evitando passaggi visibili sul browser del client.