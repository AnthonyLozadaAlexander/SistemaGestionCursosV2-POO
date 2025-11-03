/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author USUARIO
 */
public class CursoHibrido extends Curso{
    private String plataforma;
    private String ciudad;
    private int semanas;
    private int sesionesEnVivo;
    private boolean laboratorio;
    
    public CursoHibrido() {
    
    }
    
    public CursoHibrido(String plataforma, String ciudad, int semanas, int sesionesEnVivo, boolean laboratorio) {
        this.plataforma = plataforma;
        this.ciudad = ciudad;
        this.semanas = semanas;
        this.sesionesEnVivo = sesionesEnVivo;
        this.laboratorio = laboratorio;
    }

    public CursoHibrido(String plataforma, String ciudad, int semanas, int sesionesEnVivo, boolean laboratorio, String nombre, int duracionHoras, double precioBase) {
        super(nombre, duracionHoras, precioBase);
        this.plataforma = plataforma;
        this.ciudad = ciudad;
        this.semanas = semanas;
        this.sesionesEnVivo = sesionesEnVivo;
        this.laboratorio = laboratorio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getSemanas() {
        return semanas;
    }

    public void setSemanas(int semanas) {
        this.semanas = semanas;
    }

    public int getSesionesEnVivo() {
        return sesionesEnVivo;
    }

    public void setSesionesEnVivo(int sesionesEnVivo) {
        this.sesionesEnVivo = sesionesEnVivo;
    }

    public boolean isLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(boolean laboratorio) {
        this.laboratorio = laboratorio;
    }
    
    @Override
    public double calcularTotal(){
        double total = getPrecioBase();
        total = total + semanas * 20;
        total = total + sesionesEnVivo * 10;
        total = total + (plataforma.equals("Pro")? 80: 30);
        
        if(laboratorio){
            total = total + 60;
        }
        
        return total;
        
    }
    
    @Override
public String mostrarInfo() {
    return "Curso Hibrido" + "\n" +
           "Nombre: " + getNombre() + "\n" +
           "Plataforma: " + plataforma + "\n" +
           "Ciudad: " + ciudad + "\n" +
           "Duración: " + semanas + " semanas\n" +
           "Sesiones en vivo: " + sesionesEnVivo + "\n" +
           "Laboratorio: " + (laboratorio ? "Sí" : "No") + "\n" +
           "Total: $" + calcularTotal() + "\n\n";
}
}
