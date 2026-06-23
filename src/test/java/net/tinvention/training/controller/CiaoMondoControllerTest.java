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

@ExtendWith(MockitoExtension.class) 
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
  //  carichiamo in Mock MVC solo il controller e non tutta la configurazione MVC
        this.mockMvc = MockMvcBuilders.standaloneSetup(ciaoMondoController).build();
    }

    @Test
    public void testCiaoMondoMetodoEContatori() throws Exception {

        when(contatoreSessione.incrementaEGet()).thenReturn(1);
        when(contatoreGlobaleService.incrementaEGet()).thenReturn(5);

        mockMvc.perform(get("/ciao"))
                .andExpect(status().isOk())
                .andExpect(view().name("ciaoMondo"))
                .andExpect(model().attribute("visiteBrowser", 1))
                .andExpect(model().attribute("visiteTotaliWebapp", 5));
                
        // verifica che i metodi dei servizi siano stati davvero invocati
        verify(contatoreSessione).incrementaEGet();
        verify(contatoreGlobaleService).incrementaEGet();
    }

    @Test
    public void testGestisciOraSerale_DeveFareForwardABuonasera() throws Exception {

        mockMvc.perform(post("/ciao")
                .param("ora", "20")) // passiamo il parametro della form
                .andExpect(status().isOk()) 
                .andExpect(view().name("forward:/buonasera")); // verifica che ritorni un forward
                
        
        // in questa parte del programma i contatori non devono essere toccati
        verifyNoInteractions(contatoreSessione);
        verifyNoInteractions(contatoreGlobaleService);
    }

    @Test
    public void testGestisciOraDiurna_DeveFareRedirectACiao() throws Exception {
        
        mockMvc.perform(post("/ciao")
                .param("ora", "10"))
                .andExpect(status().is3xxRedirection()) 
                .andExpect(view().name("redirect:/ciao")); 
                
        verifyNoInteractions(contatoreSessione);
        verifyNoInteractions(contatoreGlobaleService);
    }
}