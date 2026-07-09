package api.request.converter;

import api.request.in.ComunicacaoInDTOFixture;
import api.request.out.ComunicacaoOutDTOFixture;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.api.dto.EmailRequestDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoConverter;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.ModoEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.swing.text.html.parser.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Date;


@ExtendWith(MockitoExtension.class)
public class ComunicacaoConverterTest {


    ComunicacaoConverter comunicacaoConverter =
            Mappers.getMapper(ComunicacaoConverter.class);

    ComunicacaoEntity comunicacaoEntity;

    ComunicacaoOutDTO comunicacaoOutDTO;

    ComunicacaoInDTO comunicacaoInDTO;

    EmailRequestDTO emailRequestDTO;

    @BeforeEach
    public void setup() {

        Date Hoje = new Date();
        comunicacaoConverter = Mappers.getMapper(ComunicacaoConverter.class);

        comunicacaoEntity = ComunicacaoEntity.builder()
                .id(123l)
                .dataHoraEnvio(new Date())
                .nomeDestinatario("usuario")
                .emailDestinatario("usuario@email.com")
                .telefoneDestinatario("1234-6789")
                .mensagem("Hello World")
                .modoDeEnvio(ModoEnvioEnum.valueOf("EMAIL"))
                .statusEnvio(StatusEnvioEnum.PENDENTE)
                .build();

        comunicacaoInDTO = ComunicacaoInDTOFixture.build(
                Hoje,
                "usuario",
                "usuario@email.com",
                "1234-6789",
                "Comunicacao",
                "Hello World",
                ModoEnvioEnum.EMAIL,
                StatusEnvioEnum.PENDENTE);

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
    void deveConverterParaComunicacaoOutDto() {

       ComunicacaoOutDTO dto = comunicacaoConverter.paraDTO(comunicacaoEntity);

        assertEquals(comunicacaoOutDTO,dto);

    }

    /*@Test
    void deveConverterParaComunicacaoInDto() {

        ComunicacaoEntity entity = comunicacaoConverter.paraEntity(comunicacaoInDTO);

        assertEquals(comunicacaoEntity, entity);

    } */
}
