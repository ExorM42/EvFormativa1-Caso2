package com.evformativa.evformativa.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evformativa.evformativa.model.Cliente;
import com.evformativa.evformativa.service.ClienteService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService serv;

    @GetMapping("/clientes")
    public List<Cliente> listarClientes() {
        return serv.listarTodos();
    }

    @GetMapping("/{correo}")
    public Cliente obtenerCliente(@PathVariable String correo) {
        return serv.encontrarPorCorreo(correo);
    }

    @PostMapping("/clientes")
    public Cliente addCliente(@RequestBody Cliente cl) {
        
        return serv.addCliente(cl);
    }

    @DeleteMapping("/clientes/{correo}")
    public boolean removeCliente(@PathVariable String correo){
        return serv.removeCliente(correo);
    }
    
    
    

}
