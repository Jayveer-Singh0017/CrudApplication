package com.singh.CrudApp.exception;

public class DataIntegrityViolation extends RuntimeException{

    public DataIntegrityViolation(String message) {
        super(message);
    }


}
