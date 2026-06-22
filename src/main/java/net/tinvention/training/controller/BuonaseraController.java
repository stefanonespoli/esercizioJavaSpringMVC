package net.tinvention.training.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BuonaseraController extends AbstractController {

    // Gestisce sia il GET che l'eventuale passaggio interno (Forward)
    @RequestMapping(value = "/buonasera", method = {RequestMethod.GET, RequestMethod.POST})
    public String buonaSera() {
        logger.info("Controller BuonaSera invocato");
        return "buonaSera"; // Ritornerà la vista buonaSera.html
    }
}