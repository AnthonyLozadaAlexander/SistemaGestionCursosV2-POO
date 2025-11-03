/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author USUARIO
 */
public class BootCampIntensivo extends Curso {
    private int dias;
    private int horasDiarias;
    private boolean mentorAsignado;
    private boolean incluyeProyecto;
    private boolean bolsaEmpleo;
    
    public BootCampIntensivo(){
        
    }

    public BootCampIntensivo(int dias, int horasDiarias, boolean mentorAsignado, boolean incluyeProyecto, boolean bolsaEmpleo) {
        this.dias = dias;
        this.horasDiarias = horasDiarias;
        this.mentorAsignado = mentorAsignado;
        this.incluyeProyecto = incluyeProyecto;
        this.bolsaEmpleo = bolsaEmpleo;
    }

    public BootCampIntensivo(int dias, int horasDiarias, boolean mentorAsignado, boolean incluyeProyecto, boolean bolsaEmpleo, String nombre, int duracionHoras, double precioBase) {
        super(nombre, duracionHoras, precioBase);
        this.dias = dias;
        this.horasDiarias = horasDiarias;
        this.mentorAsignado = mentorAsignado;
        this.incluyeProyecto = incluyeProyecto;
        this.bolsaEmpleo = bolsaEmpleo;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public int getHorasDiarias() {
        return horasDiarias;
    }

    public void setHorasDiarias(int horasDiarias) {
        this.horasDiarias = horasDiarias;
    }

    public boolean isMentorAsignado() {
        return mentorAsignado;
    }

    public void setMentorAsignado(boolean mentorAsignado) {
        this.mentorAsignado = mentorAsignado;
    }

    public boolean isIncluyeProyecto() {
        return incluyeProyecto;
    }

    public void setIncluyeProyecto(boolean incluyeProyecto) {
        this.incluyeProyecto = incluyeProyecto;
    }

    public boolean isBolsaEmpleo() {
        return bolsaEmpleo;
    }

    public void setBolsaEmpleo(boolean bolsaEmpleo) {
        this.bolsaEmpleo = bolsaEmpleo;
    }
    
    @Override
    public double calcularTotal(){
        double total = getPrecioBase();
        total = total + dias * horasDiarias * 3;
        
        if(mentorAsignado){
            total = total + 200;
        }
        
        if(incluyeProyecto){
            total = total + 100;
        }
        
        if(bolsaEmpleo){
            total = total + 150;
        }
        
        return total;           
    }
    
    @Override
public String mostrarInfo() {
    return "Curso BootCampIntensivo" + "Nombre: " + getNombre() + "\n" +
           "Duración total: " + getDuracionHoras() + " horas\n" +
           "Precio base: $" + getPrecioBase() + "\n" +
           "Días del bootcamp: " + dias + "\n" +
           "Horas por día: " + horasDiarias + "\n" +
           "Mentor asignado: " + mentorAsignado + "\n" +
           "Incluye proyecto: " + incluyeProyecto + "\n" +
           "Bolsa de empleo: " + bolsaEmpleo + "\n" +
           "Precio total: $" + calcularTotal() + "\n\n";
}
}
