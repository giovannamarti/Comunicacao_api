package business;

import api.request.in.ComunicacaoInDTOFixture;
import api.request.out.ComunicacaoOutDTOFixture;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoConverter;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.ModoEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.repositories.ComunicacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

import static com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum.CANCELADO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ComunicacaoServiceTest {

    @InjectMocks
    private ComunicacaoService comunicacaoService;

    @Mock
    private ComunicacaoRepository comunicacaoRepository;

    @Mock
    private ComunicacaoConverter comunicacaoConverter;

    private ComunicacaoEntity comunicacaoEntity;
    private ComunicacaoOutDTO comunicacaoOutDTO;
    private ComunicacaoInDTO comunicacaoInDTO;

    @BeforeEach
    public void setup() {

        LocalDateTime ldt = LocalDateTime.of(2026, 7, 1, 10, 30, 0);

        Date Hoje = Date.from(
                ldt.atZone(ZoneId.systemDefault()).toInstant()
        );

        comunicacaoEntity = ComunicacaoEntity.builder()
                .id(1234L)
                .dataHoraEnvio(Hoje)
                .nomeDestinatario("usuario")
                .emailDestinatario("usuario@email.com")
                .telefoneDestinatario("1234-6789")
                .mensagem("Hello World")
                .modoDeEnvio(ModoEnvioEnum.EMAIL)
                .statusEnvio(StatusEnvioEnum.PENDENTE)
                .build();

        comunicacaoOutDTO = ComunicacaoOutDTOFixture.build(
                Hoje,
                "usuario",
                "usuario@email.com",
                "1234-6789",
                "Comunicacao",
                "Hello World",
                ModoEnvioEnum.EMAIL,
                StatusEnvioEnum.PENDENTE);

        comunicacaoInDTO = ComunicacaoInDTOFixture.build(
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
    void deveAgendarComunicacao() {

        // ARRANGE
        when(comunicacaoConverter.paraEntity(any()))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoRepository.save(any()))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoConverter.paraDTO(any()))
                .thenReturn(comunicacaoOutDTO);

        // ACT
        ComunicacaoOutDTO outDTO =
                comunicacaoService.agendarComunicacao(comunicacaoInDTO);

        // ASSERT
        assertEquals(comunicacaoOutDTO, outDTO);

        verify(comunicacaoRepository).save(any());
    }


    @Test
    void buscarStatusComunicacao() {

        // ARRANGE
        when(comunicacaoConverter.paraEntity(any()))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoRepository.save(any()))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoConverter.paraDTO(any()))
                .thenReturn(comunicacaoOutDTO);

        // ACT
        ComunicacaoOutDTO outDTO =
                comunicacaoService.agendarComunicacao(comunicacaoInDTO);

        // ASSERT
        assertEquals(comunicacaoOutDTO, outDTO);

        verify(comunicacaoRepository).save(any());
    }


    @Test
    void deveCancelarStatusComunicacao() {

        // ARRANGE
        when(comunicacaoRepository.findByEmailDestinatario("usuario@gmail.com"))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoRepository.save(any()))
                .thenReturn(comunicacaoEntity);

        when(comunicacaoConverter.paraDTO(any()))
                .thenReturn(comunicacaoOutDTO);

        // ACT
        comunicacaoService.cancelarStatusComunicacao("usuario@gmail.com");

        // ASSERT
        assertEquals(StatusEnvioEnum.CANCELADO, comunicacaoEntity.getStatusEnvio());

        verify(comunicacaoRepository).findByEmailDestinatario("usuario@gmail.com");
        verify(comunicacaoRepository).save(comunicacaoEntity);
    }


}







