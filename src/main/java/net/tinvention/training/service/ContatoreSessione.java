package net.tinvention.training.service;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class ContatoreSessione extends AbstractService {

    private int conteggio = 0;

    
    
    public synchronized int incrementaEGet() {
        conteggio++;
        logger.debug("Contatore sessione incrementato: " + conteggio);
        return conteggio;
    }
}