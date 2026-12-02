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
import java.time.LocalDate;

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
    private LocalDate ultimaAlarma;

    //Constructor vacio
    public RelojDigitalBean() {
        actualizarHora();

        temporizador = new Timer(1000, e -> {
            actualizarHora();
            comprobarAlarma();
        });
        temporizador.start();
    }

    //Metodo Actualizar Hora
    public void actualizarHora() {

        LocalTime ahora = LocalTime.now();

        if (formatoHoras) {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm:ss a");
            String horaActual = ahora.format(formato);
            setText(horaActual);
        } else {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
            String horaActual = ahora.format(formato);
            setText(horaActual);
        }

    }

    //Metodo Comprobar Alarma
    private void comprobarAlarma() {
        if (alarmaActiva) {

            LocalTime ahora = LocalTime.now();
            if (ahora.getHour() == horaAlarma
                    && ahora.getMinute() == minutoAlarma
                    && ahora.getSecond() == 0) {

                ultimaAlarma = LocalDate.now();
                System.out.println(textoAlarma);
            }
        }

    }

    //Getter - Setter
    public boolean isFormatoHoras() {
        return formatoHoras;
    }

    public void setFormatoHoras(boolean formatoHoras) {
        this.formatoHoras = formatoHoras;
        actualizarHora();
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
