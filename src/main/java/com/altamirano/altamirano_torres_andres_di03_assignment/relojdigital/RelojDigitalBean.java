/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.altamirano.altamirano_torres_andres_di03_assignment.relojdigital;

import javax.swing.JLabel;
import java.io.Serializable;
import javax.swing.Timer;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Andrés
 */
public class RelojDigitalBean extends JLabel implements Serializable {

    private boolean formatoHoras;

    private boolean alarmaActiva;
    private int minutoAlarma;
    private int horaAlarma;
    private String textoAlarma;
    private Timer temporizador;

    //Constructor vacio
    public RelojDigitalBean() {
    }

    //Getter - Setter
    public boolean isFormatoHoras() {
        return formatoHoras;
    }

    public void setFormatoHoras(boolean formatoHoras) {
        this.formatoHoras = formatoHoras;
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
    }

    public int getMinutos() {
        return minutoAlarma;
    }

    public void setMinutos(int minutos) {
        this.minutoAlarma = minutos;
    }

    public int getHora() {
        return horaAlarma;
    }

    public void setHora(int hora) {
        this.horaAlarma = hora;
    }

    public String getTexto() {
        return textoAlarma;
    }

    public void setTexto(String texto) {
        this.textoAlarma = texto;
    }

}
