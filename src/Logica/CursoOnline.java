/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author USUARIO
 */
public class CursoOnline extends Curso {
    private String plataforma;
    private int horasGrabadas;
    private int horasEnVivo;
    private boolean tutoriasIncluidas;
    private boolean certificado;
    
    public CursoOnline(){
        
    }

    public CursoOnline(String plataforma, int horasGrabadas, int horasEnVivo, boolean tutoriasIncluidas, boolean certificado) {
        this.plataforma = plataforma;
        this.horasGrabadas = horasGrabadas;
        this.horasEnVivo = horasEnVivo;
        this.tutoriasIncluidas = tutoriasIncluidas;
        this.certificado = certificado;
    }

    public CursoOnline(String plataforma, int horasGrabadas, int horasEnVivo, boolean tutoriasIncluidas, boolean certificado, String nombre, int duracionHoras, double precioBase) {
        super(nombre, duracionHoras, precioBase);
        this.plataforma = plataforma;
        this.horasGrabadas = horasGrabadas;
        this.horasEnVivo = horasEnVivo;
        this.tutoriasIncluidas = tutoriasIncluidas;
        this.certificado = certificado;
    }
    
    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getHorasGrabadas() {
        return horasGrabadas;
    }

    public void setHorasGrabadas(int horasGrabadas) {
        this.horasGrabadas = horasGrabadas;
    }

    public int getHorasEnVivo() {
        return horasEnVivo;
    }

    public void setHorasEnVivo(int horasEnVivo) {
        this.horasEnVivo = horasEnVivo;
    }

    public boolean isTutoriasIncluidas() {
        return tutoriasIncluidas;
    }

    public void setTutoriasIncluidas(boolean tutoriasIncluidas) {
        this.tutoriasIncluidas = tutoriasIncluidas;
    }

    public boolean isCertificado() {
        return certificado;
    }

    public void setCertificado(boolean certificado) {
        this.certificado = certificado;
    }
    
    @Override
    public double calcularTotal(){
        double total = getPrecioBase();
        total = horasGrabadas * 10;
        total = horasEnVivo * 20;
           
        if(tutoriasIncluidas) total = total + 100;          
        if(certificado) total = total + 80;        
        
        
        return total;
    }
    
    @Override
    public String mostrarInfo(){
        String infoPadre = super.mostrarInfo();
        return  "\"Curso En Linea\"" + "\n" + infoPadre + "\n" +
                "Plataforma: " + plataforma + "\n" +
                "Horas Grabadas: " + horasGrabadas + "\n" +
                "Horas en vivo: " + horasEnVivo + "\n" +
                "Tutorias Incluidas: " + (tutoriasIncluidas ? "Si" : "No") + "\n" + 
                "Certificado: " + (certificado ? "Si" : "No") + "\n" +
                "Total Pagar: " + calcularTotal() + "\n\n";
               
    }
}
