package api.request.in;

import com.luizalebs.comunicacao_api.api.dto.EmailRequestDTO;

public class EmailRequestDTOFixture {
    public static EmailRequestDTO build(
     String emailDestinatario,
     String assunto,
     String mensagem){

    return new EmailRequestDTO(emailDestinatario,assunto,mensagem);

    }



}
