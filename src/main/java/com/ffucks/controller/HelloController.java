package com.ffucks.controller;

import com.ffucks.service.HelloService;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/hello")
public class HelloController {

    private final HelloService service;

    public HelloController(HelloService service) {
        this.service = service;
    }

    @Get
    public String hello() {
        return service.getMessage();
    }

    public String create(@RequestBody GreetingRequest request) {
        return request.getMessage();
    }
}
