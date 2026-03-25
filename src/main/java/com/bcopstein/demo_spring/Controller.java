package com.bcopstein.demo_spring;

import java.util.LinkedList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    private List<Livro> livros;
    
    public Controller(){
        livros = new LinkedList<>();
        livros.add(new Livro(10,"Spring Boot em 10 liçoes","Huguinho Pato",2001));
        livros.add(new Livro(20,"NodeJS em 10 liçoes","Huguinho Pato",2003));
        livros.add(new Livro(30,"React em 10 liçoes","Zezinho Pato",2001));
    }

    @GetMapping("")
    @CrossOrigin(origins="*")
    public String welcomeMessage(){
        return "Bem vindo a Biblioteca da PUCRS";
    }

    @GetMapping("/livros")
    @CrossOrigin(origins="*")
    public List<Livro> listaDeLivros(){
        return livros;
    }
}
