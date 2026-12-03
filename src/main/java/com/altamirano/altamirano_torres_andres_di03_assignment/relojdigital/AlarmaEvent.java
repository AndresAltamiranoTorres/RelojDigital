/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.altamirano.altamirano_torres_andres_di03_assignment.relojdigital;

import java.util.EventObject;

/**
 *
 * @author Andrés
 */
public class AlarmaEvent extends EventObject {

    private String mensaje;

    public AlarmaEvent(Object source, String mensaje) {
        super(source);
        this.mensaje = mensaje;
    }

    //Getter
    public String getMensaje() {
        return mensaje;
    }

}
