package br.com.erp.admin.exception;

public class QuantidadeUsuariosExcedidaException extends RuntimeException {
    
	private static final long serialVersionUID = 1L;

	public QuantidadeUsuariosExcedidaException(String message) {
        super(message);
    }
}