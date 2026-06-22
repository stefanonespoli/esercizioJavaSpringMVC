package net.tinvention.training.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ContatoreGlobaleService extends AbstractService {

    private final AtomicInteger conteggioGlobale = new AtomicInteger(0);

    public int incrementaEGet() {
        int valoreAttuale = conteggioGlobale.incrementAndGet();
        logger.info("Contatore globale incrementato. Totale webapp: " + valoreAttuale);
        return valoreAttuale;
    }
}