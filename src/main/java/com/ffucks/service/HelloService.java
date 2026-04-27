package com.ffucks.service;

import jakarta.inject.Singleton;

@Singleton
public class HelloService {

    public String getMessage() {
        return "Hello from Service!";
    }
}
