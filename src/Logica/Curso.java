/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author USUARIO
 */
public class Curso {
    private String nombre;
    private int duracionHoras;
    private double precioBase;
    
    public Curso(){
        
    }

    public Curso(String nombre, int duracionHoras, double precioBase) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.precioBase = precioBase;
    }
    
    
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setDuracionHoras(int duracionHoras){
        this.duracionHoras = duracionHoras;
    }
    
    public void setPrecioBase(double precioBase){
        this.precioBase = precioBase;
    }
    
    public String getNombre(){
       return nombre;
    }
    
    public int getDuracionHoras(){
        return duracionHoras;
    }
    
    public double getPrecioBase(){
        return precioBase;
    }
    
    public double calcularTotal(){
        double total = precioBase;
        return total;
    }
    
    
    public String mostrarInfo(){
        return "Precio Base: " + precioBase + "\n" + 
               "Duracion Horas: " + duracionHoras + "\n" +
               "Nombre: " + nombre + "\n\n";
    }
    
}
