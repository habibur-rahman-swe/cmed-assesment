package com.cdme.pres.app.exception;

public class PrescriptionNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;

	public PrescriptionNotFoundException(Long id) {
		super("Prescription not found with id: " + id);
	}
}
