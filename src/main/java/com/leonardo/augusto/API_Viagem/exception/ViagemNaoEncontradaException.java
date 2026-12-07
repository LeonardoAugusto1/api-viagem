package com.leonardo.augusto.API_Viagem.exception;

public class ViagemNaoEncontradaException extends RuntimeException {
    public ViagemNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}
