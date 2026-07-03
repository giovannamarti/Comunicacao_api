package com.luizalebs.comunicacao_api.infraestructure.client.config;

import com.luizalebs.comunicacao_api.infraestructure.exception.BusinessException;
import com.luizalebs.comunicacao_api.infraestructure.exception.ConflictException;
import com.luizalebs.comunicacao_api.infraestructure.exception.ResourceNotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 409:
                return new ConflictException("Erro atributo já existente");
            case 404:
                return new ResourceNotFoundException("Erro atributo não encontrado");
            case 401:
                return new ConflictException("Erro atributo não autorizado");
            case 400:
                return new ConflictException("Requisição inválida");
            default:
                return new BusinessException("Erro de servidor");
        }
    }
}
