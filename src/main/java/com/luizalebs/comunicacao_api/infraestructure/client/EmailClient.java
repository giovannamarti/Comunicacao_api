package com.luizalebs.comunicacao_api.infraestructure.client;

import com.luizalebs.comunicacao_api.api.dto.EmailRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "notificacao", url = "${notificacao.urlcompleta}")
public interface EmailClient {

    @PostMapping
    void enviarEmail(@RequestBody EmailRequestDTO dto);

    }