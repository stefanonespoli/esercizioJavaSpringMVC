package net.tinvention.training.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import net.tinvention.training.config.AbstractTest;

public class ContatoreServiziTest extends AbstractTest {

    @Autowired
    private ContatoreGlobaleService contatoreGlobaleService;


    @Test
    public void testContatoreGlobaleMantieneLoStatoTraInvocazioni() {
        
        int primoIncremento = contatoreGlobaleService.incrementaEGet();
        int secondoIncremento = contatoreGlobaleService.incrementaEGet();
        
        // testo che il secondo valore sia esattamente il precedente + 1
        assertEquals(primoIncremento + 1, secondoIncremento, 
            "ERRORE: Il contatore globale non sta mantenendo lo stato in memoria tra un'invocazione e l'altra!");
    }


    @Test
    public void testContatoreGlobaleConcorrenzaMultiThread() throws InterruptedException {
        
        int valoreIniziale = contatoreGlobaleService.incrementaEGet(); // prendo il punto di partenza
        
        // creo duethread paralleli che invocano il servizio contemporaneamente
        Thread t1 = new Thread(() -> contatoreGlobaleService.incrementaEGet());
        Thread t2 = new Thread(() -> contatoreGlobaleService.incrementaEGet());
        
        t1.start();
        t2.start();
        
        t1.join(); 
        t2.join(); 
        
        int valoreFinale = contatoreGlobaleService.incrementaEGet();
        
        // avendo fatto 3 incrementi , il valore finale deve essere valoreIniziale + 3
        assertEquals(valoreIniziale + 3, valoreFinale, 
            "ERRORE: Sotto carico multi-thread il contatore ha perso dei numeri (Race Condition)!");
    }
}