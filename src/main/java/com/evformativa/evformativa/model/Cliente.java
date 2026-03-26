package com.evformativa.evformativa.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class Cliente {

    private int id;
    private String nombre;
    private String correo;
    private int edad;

}
