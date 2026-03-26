package com.evformativa.evformativa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.evformativa.evformativa.model.Cliente;
import com.evformativa.evformativa.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {


    private final ClienteRepository rep;

    public Cliente encontrarPorID(int id){
        
        if (id > 0) {

            return rep.findById(id);
            
        }else{
            return null;
        }
    }

    public List<Cliente> listarTodos(){
        
        return rep.listClientes();
        
    }


    public Cliente addCliente(Cliente cl){
        if (cl.getEdad() > 0 && cl.getCorreo() != null && !cl.getNombre().isBlank()) {
            return rep.addCliente(cl);
        }else{
            return null;
        }
    }

    public boolean removeCliente(String correo){
        if (correo != null && correo.length() > 5) {
            return rep.removeCliente(correo);
        }else{
            return false;
        }
    }

    public Cliente encontrarPorCorreo(String correo){
        if (correo != null && correo.length() > 5) {
            return rep.findByEmail(correo);
            
        }else{
            return null;
        }
    }

}
