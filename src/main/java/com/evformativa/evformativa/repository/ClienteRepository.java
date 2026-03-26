package com.evformativa.evformativa.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.evformativa.evformativa.model.Cliente;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Repository
public class ClienteRepository {

    private List<Cliente> listaClientes = new ArrayList<>();

    private ClienteRepository(){

        listaClientes.add(new Cliente(1, "Esteban", "es.zavala@duocuc.cl", 45));
        listaClientes.add(new Cliente(2, "Esteban2", "Silvestre1313@duocuc.cl", 12));



    }

    public Cliente addCliente(Cliente cl){
        listaClientes.add(cl);
        return cl;
    }

    public List<Cliente> listClientes(){
        return listaClientes;
    }

    public Cliente findByEmail(String correo){
        for (Cliente cliente : listaClientes) {
                if (correo == cliente.getCorreo()) {

                    return cliente;
                }
            
        }
        return null;
        
    }

    public boolean removeCliente(String correo){


        for (Cliente cliente : listaClientes) {
            
            if (correo.equalsIgnoreCase(cliente.getCorreo())) {

                return listaClientes.remove(cliente);
                
            }
        }
        return false;
    }

    public Cliente findById(int id){
        for (Cliente cliente : listaClientes) {
            if (id == cliente.getId()) {
                return cliente;
            }
        }
        return null;
    }

}
