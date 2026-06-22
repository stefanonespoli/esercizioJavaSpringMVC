package net.tinvention.training.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import net.tinvention.training.service.ContatoreGlobaleService;
import net.tinvention.training.service.ContatoreSessione;

@ExtendWith(MockitoExtension.class) // Hook leggero per JUnit 5, NON carica l'intero ApplicationContext!
public class CiaoMondoControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ContatoreSessione contatoreSessione;

    @Mock
    private ContatoreGlobaleService contatoreGlobaleService;

    @InjectMocks
    private CiaoMondoController ciaoMondoController;

    @BeforeEach
    public void setup() {
        // Inizializza MockMvc in modalità Standalone focalizzandosi unicamente sul controller
        // Senza caricare la parte pesante di configurazione MVC
        this.mockMvc = MockMvcBuilders.standaloneSetup(ciaoMondoController).build();
    }

    @Test
    public void testCiaoMondoMetodoEContatori() throws Exception {
        // 1. Configuri i parametri e i comportamenti dei servizi
        when(contatoreSessione.incrementaEGet()).thenReturn(1);
        when(contatoreGlobaleService.incrementaEGet()).thenReturn(5);

        // 2. Esegui il test sul metodo del controller
        mockMvc.perform(get("/ciao"))
                .andExpect(status().isOk())
                .andExpect(view().name("ciaoMondo"))
                .andExpect(model().attribute("visiteBrowser", 1))
                .andExpect(model().attribute("visiteTotaliWebapp", 5));
                
        // Verifica che i metodi dei servizi siano stati effettivamente invocati
        verify(contatoreSessione).incrementaEGet();
        verify(contatoreGlobaleService).incrementaEGet();
    }

    @Test
    public void testGestisciOraSerale_DeveFareForwardABuonasera() throws Exception {
        // Testiamo il comportamento con un parametro "serale" (es. ore 20)
        mockMvc.perform(post("/ciao")
                .param("ora", "20")) // Passiamo il parametro della form
                .andExpect(status().isOk()) // Il forward interno restituisce comunque 200 OK
                .andExpect(view().name("forward:/buonasera")); // Verifica che ritorni il FORWARD
                
        // In questo flusso della POST, i contatori non vengono toccati
        verifyNoInteractions(contatoreSessione);
        verifyNoInteractions(contatoreGlobaleService);
    }

    @Test
    public void testGestisciOraDiurna_DeveFareRedirectACiao() throws Exception {
        // Testiamo il comportamento con un parametro "diurno" (es. ore 10)
        mockMvc.perform(post("/ciao")
                .param("ora", "10"))
                .andExpect(status().is3xxRedirection()) // Il redirect deve restituire uno status 3xx
                .andExpect(view().name("redirect:/ciao")); // Verifica che l'utente venga reindirizzato alla GET
                
        verifyNoInteractions(contatoreSessione);
        verifyNoInteractions(contatoreGlobaleService);
    }
}