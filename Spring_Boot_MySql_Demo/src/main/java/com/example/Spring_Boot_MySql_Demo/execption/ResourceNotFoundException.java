package com.example.Spring_Boot_MySql_Demo.execption;

public class ResourceNotFoundException extends  RuntimeException {

    public ResourceNotFoundException(String message){
        super(message);
    }
}
