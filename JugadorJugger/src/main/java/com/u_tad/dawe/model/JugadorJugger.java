package com.u_tad.dawe.model;

public class JugadorJugger {
    // Atributos privados (nadie los puede modificar directamente desde fuera) 
    private String nombre;         
    private int dorsal;            
    private int kilosGolpeados;    
    private int paradas;           
    private int tiempoEnCampo;     // En segundos o minutos 

    // Constructor obligatorio: Se ejecuta al "crear" el guerrero 
    // Solo pide nombre y dorsal, el resto de estadísticas empiezan en 0 
    public JugadorJugger(String nombre, int dorsal) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.kilosGolpeados = 0;
        this.paradas = 0;
        this.tiempoEnCampo = 0;
    }

    // Métodos Getters (para leer los datos) y Setters (para actualizarlos) 
    public String getNombre() {
    	return nombre; 
    }
    public int getDorsal() {
    	return dorsal; 
    }

    public int getKilosGolpeados() {
    	return kilosGolpeados; 
    }
    public void setKilosGolpeados(int kilosGolpeados) {
    	this.kilosGolpeados = kilosGolpeados; 
    }

    public int getParadas() {
    	return paradas; 
    }
    public void setParadas(int paradas) {
    	this.paradas = paradas; 
    }

    public int getTiempoEnCampo() {
    	return tiempoEnCampo; 
    }
    public void setTiempoEnCampo(int tiempoEnCampo) {
    	this.tiempoEnCampo = tiempoEnCampo; 
    }

    // toString(): Convierte los datos del guerrero a texto para imprimir su ficha 
    @Override
    public String toString() {
        return "Ficha Guerrero [Nombre=" + nombre + ", Dorsal=" + dorsal + 
               ", Kilos Golpeados=" + kilosGolpeados + ", Paradas=" + paradas + 
               ", Tiempo en Campo=" + tiempoEnCampo + "]";
    }
}
