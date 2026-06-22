package net.tinvention.training.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import net.tinvention.training.service.ContatoreGlobaleService;
import net.tinvention.training.service.ContatoreSessione;

@Controller
public class CiaoMondoController extends AbstractController {

    @Autowired
    private ContatoreSessione contatoreSessione;

    @Autowired
    private ContatoreGlobaleService contatoreGlobaleService;

    @GetMapping("/ciao")
    public String ciaoMondo(Model model) {
        logger.info("Ricevuta richiesta GET sul controller CiaoMondo");

        int visiteBrowser = contatoreSessione.incrementaEGet();
        int visiteTotaliWebapp = contatoreGlobaleService.incrementaEGet();

        // Passiamo i dati al model per Thymeleaf
        model.addAttribute("visiteBrowser", visiteBrowser);
        model.addAttribute("visiteTotaliWebapp", visiteTotaliWebapp);

        return "ciaoMondo";
    }
    
    
    
    @GetMapping("/")
    public String home() {
        logger.info("Accesso alla rotta radice (Home Page). Reindirizzo su index");
        return "index"; // Dice a Thymeleaf di caricare /WEB-INF/views/index.html
    }
    
    
    
    @PostMapping("/ciao")
    public String gestisciOra(@RequestParam("ora") int ora) {
        logger.info("Ricevuta richiesta POST su /ciao con ora: " + ora);

        // Definiamo la fascia serale (es. dalle 18 in poi)
        if (ora >= 18 && ora <= 23) {
            logger.info("Ora serale rilevata. Eseguo FORWARD verso /buonasera");
            return "forward:/buonasera";
        } else {
            logger.info("Ora non serale. Eseguo REDIRECT verso la GET di /ciao");
            return "redirect:/ciao";
        }
    }
} 