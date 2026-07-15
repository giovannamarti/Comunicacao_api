package com.luizalebs.comunicacao_api.business.service;

import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoConverter;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.repositories.ComunicacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ComunicacaoService {

    private final ComunicacaoRepository repository;
    private final ComunicacaoConverter comunicacaoConverter;

    public ComunicacaoOutDTO agendarComunicacao(ComunicacaoInDTO dto) {


        if (dto == null) {
            throw new IllegalArgumentException("DTO não pode ser nulo");
        }


        ComunicacaoEntity entity = comunicacaoConverter.paraEntity(dto);

        if (entity == null) {
            throw new IllegalStateException("Erro ao converter DTO para Entity");
        }

        entity.setStatusEnvio(StatusEnvioEnum.PENDENTE);


        ComunicacaoEntity savedEntity = repository.save(entity);


        return comunicacaoConverter.paraDTO(savedEntity);
    }

    public ComunicacaoOutDTO buscarStatusComunicacao(String emailDestinatario) {

        ComunicacaoEntity entity = repository.findByEmailDestinatario(emailDestinatario);

        if (entity == null) {
            throw new IllegalArgumentException("Comunicação não encontrada");
        }

        return comunicacaoConverter.paraDTO(entity);

    }

    public List<ComunicacaoOutDTO> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {

        return

                comunicacaoConverter.paraListaDTO(repository.findBydataHoraEnvioBetween(dataInicial, dataFinal));
    }

    public ComunicacaoOutDTO cancelarStatusComunicacao(String emailDestinatario) {

        ComunicacaoEntity entity = repository.findByEmailDestinatario(emailDestinatario);

        if (entity == null) {
            throw new IllegalArgumentException("Comunicação não encontrada");
        }

        entity.setStatusEnvio(StatusEnvioEnum.CANCELADO);

        ComunicacaoEntity updatedEntity = repository.save(entity);

        return comunicacaoConverter.paraDTO(updatedEntity);

    }

    public ComunicacaoOutDTO alterarStatusComunicacao(String emailDestinatario) {

        ComunicacaoEntity entity = repository.findByEmailDestinatario(emailDestinatario);

        if (entity == null) {
            throw new IllegalArgumentException("Comunicação não encontrada");
        }

        entity.setStatusEnvio(StatusEnvioEnum.ENVIADO);

        ComunicacaoEntity updatedEntity = repository.save(entity);

        return comunicacaoConverter.paraDTO(updatedEntity);


    }
}
