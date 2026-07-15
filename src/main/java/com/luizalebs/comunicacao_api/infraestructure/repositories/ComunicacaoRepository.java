package com.luizalebs.comunicacao_api.infraestructure.repositories;

import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ComunicacaoRepository extends CrudRepository<ComunicacaoEntity, Long> {

    List<ComunicacaoEntity> findBydataHoraEnvioBetween(LocalDateTime dataInicial,
                                                       LocalDateTime dataFinal);

    ComunicacaoEntity findByEmailDestinatario(String nomeDestinatario);

}
