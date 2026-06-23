package net.tinvention.training.service;

import org.springframework.stereotype.Service;

@Service
public class ContatoreGlobaleService extends AbstractService {

	private int conteggioGlobale = 0;
    
    

    public synchronized int incrementaEGet() {

        conteggioGlobale++;
        logger.info("Contatore globale incrementato. Totale webapp: " + conteggioGlobale);
        return conteggioGlobale;
    }
}