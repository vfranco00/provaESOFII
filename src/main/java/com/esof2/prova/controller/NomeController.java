package com.esof2.prova.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NomeController {

    @GetMapping("/")
    public String meuNome() {
        return "Victor Eugênio Franco Magalhães Caetano"; 
    }
}