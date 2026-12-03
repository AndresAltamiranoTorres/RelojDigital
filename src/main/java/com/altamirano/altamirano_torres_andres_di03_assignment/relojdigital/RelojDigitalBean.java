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
import java.util.ArrayList;
import java.util.List;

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
    private List<AlarmaListener> listeners = new ArrayList<>();

    //Constructor vacio
    public RelojDigitalBean() {
        setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 32));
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
            LocalDate hoy = LocalDate.now();

            if (ahora.getHour() == horaAlarma
                    && ahora.getMinute() == minutoAlarma
                    && !hoy.equals(ultimaAlarma)) {

                ultimaAlarma = hoy;
                lanzarAlarma();
            }
        }
    }

    //Metodo para enviar Alarma
    private void lanzarAlarma() {

        AlarmaEvent evento = new AlarmaEvent(this, textoAlarma);

        for (AlarmaListener listener : listeners) {
            listener.alarmaActivada(evento);
        }
    }

    //Metodo para escuchar Listener
    public void addAlarmaListener(AlarmaListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    //Metodo para dejar de escuchar Listener
    public void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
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
        if (minutos < 0 || minutos > 59) {
            throw new IllegalArgumentException("Los minutos deben estar entre 0 y 59");
        }
        this.minutoAlarma = minutos;
        ultimaAlarma = null;
    }

    public int getHora() {
        return horaAlarma;
    }

    public void setHora(int hora) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23");
        }
        this.horaAlarma = hora;
        ultimaAlarma = null;
    }

    public String getTexto() {
        return textoAlarma;
    }

    public void setTexto(String texto) {
        this.textoAlarma = texto;
    }

}
