package br.com.erp.exceptions;

public class SpringErpException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public SpringErpException(String exMessage, Exception exception) {
        super(exMessage, exception);
    }

    public SpringErpException(String exMessage) {
        super(exMessage);
    }
}