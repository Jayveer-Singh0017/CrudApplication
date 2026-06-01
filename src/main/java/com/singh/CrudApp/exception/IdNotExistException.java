package com.singh.CrudApp.exception;

public class IdNotExistException extends RuntimeException{

    public IdNotExistException(String message){
        super(message);
    }
}
