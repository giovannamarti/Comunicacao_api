package api.request;

import api.request.in.ComunicacaoInDTOFixture;
import api.request.out.ComunicacaoOutDTOFixture;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.luizalebs.comunicacao_api.api.ComunicacaoController;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.infraestructure.enums.ModoEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class ComunicacaoControllerTest {


    @InjectMocks
    ComunicacaoController controller;

    @Mock
    ComunicacaoService comunicacaoService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String url, urlGet;

    private ComunicacaoInDTO comunicacaoInDTO;

    private ComunicacaoOutDTO comunicacaoOutDTO;

    private String json;

    @BeforeEach
    void setup() throws JsonProcessingException {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).alwaysDo(print()).build();
        url = "/comunicacao/agendar";
        urlGet = "/comunicacao";

        LocalDateTime ldt = LocalDateTime.of(2026, 7, 1, 10, 30, 0);

        Date Hoje = Date.from(
                ldt.atZone(ZoneId.systemDefault()).toInstant()
        );


        comunicacaoInDTO = ComunicacaoInDTOFixture.build(
                Hoje,
                "usuario",
                "usuario@email.com",
                "1234-6789",
                "Comunicacao",
                "Hello World",
                ModoEnvioEnum.EMAIL,
                StatusEnvioEnum.PENDENTE);
        json = objectMapper.writeValueAsString(comunicacaoInDTO);

        comunicacaoOutDTO = ComunicacaoOutDTOFixture.build(
                Hoje,
                "usuario",
                "usuario@email.com",
                "1234-6789",
                "Comunicacao",
                "Hello World",
                ModoEnvioEnum.EMAIL,
                StatusEnvioEnum.PENDENTE);

    }

    @Test
    void deveAgendarComunicacao() throws Exception {

        when(comunicacaoService.agendarComunicacao(any())).thenReturn(comunicacaoOutDTO);
        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(json)
        ).andExpect(status().isOk());

        verify(comunicacaoService).agendarComunicacao(any());
        verifyNoMoreInteractions(comunicacaoService);

    }

    @Test
    void naodeveAgendarComunicacaoCasoJsonNull() throws Exception {

        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoInteractions(comunicacaoService);

    }

    @Test
    void deveBuscarStatusComunicacao() throws Exception {

        mockMvc.perform(get(urlGet)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("emailDestinatario", "usuario@gmail.com")

        ).andExpect(status().isOk());

        verify(comunicacaoService).buscarStatusComunicacao(any());
        verifyNoMoreInteractions(comunicacaoService);

    }

    @Test
    void naoDeveBuscarStatusComunicacao() throws Exception {

        mockMvc.perform(get(urlGet)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)

        ).andExpect(status().isBadRequest());

        verifyNoInteractions(comunicacaoService);

    }
}






