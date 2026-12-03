/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.altamirano.altamirano_torres_andres_di03_assignment.relojdigital;

import java.util.EventListener;

/**
 *
 * @author Andrés
 */
public interface AlarmaListener extends EventListener {

    void alarmaActivada(AlarmaEvent evento);
}
