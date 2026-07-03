package com.luizalebs.comunicacao_api.infraestructure.exception;

public class BusinessException extends RuntimeException{

    public BusinessException(String mensagem){
        super(mensagem);
    }

    public BusinessException(String mensagem, Throwable throwable){
        super(mensagem);
    }
}
