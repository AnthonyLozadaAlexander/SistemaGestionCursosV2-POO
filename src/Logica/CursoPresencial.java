/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

/**
 *
 * @author USUARIO
 */
public class CursoPresencial extends Curso {
     private String Ciudad;
    private int aforo;
    private String salon;
    private boolean materiasIncluidos;
    private boolean coffeeBreak;
    
    public CursoPresencial(){
        
    }

    public CursoPresencial(String Ciudad, int aforo, String salon, boolean materiasIncluidos, boolean coffeeBreak) {
        this.Ciudad = Ciudad;
        this.aforo = aforo;
        this.salon = salon;
        this.materiasIncluidos = materiasIncluidos;
        this.coffeeBreak = coffeeBreak;
    }

    public CursoPresencial(String Ciudad, int aforo, String salon, boolean materiasIncluidos, boolean coffeeBreak, String nombre, int duracionHoras, double precioBase) {
        super(nombre, duracionHoras, precioBase);
        this.Ciudad = Ciudad;
        this.aforo = aforo;
        this.salon = salon;
        this.materiasIncluidos = materiasIncluidos;
        this.coffeeBreak = coffeeBreak;
    }
    

    public String getCiudad() {
        return Ciudad;
    }

    public void setCiudad(String Ciudad) {
        this.Ciudad = Ciudad;
    }

    public int getAforo() {
        return aforo;
    }

    public void setAforo(int aforo) {

        this.aforo = aforo;
        
    }

    public String getSalon() {
        return salon;
    }

    public void setSalon(String salon) {
        this.salon = salon;
    }

    public boolean isMateriasIncluidos() {
        return materiasIncluidos;
    }

    public void setMateriasIncluidos(boolean materiasIncluidos) {
        this.materiasIncluidos = materiasIncluidos;
    }

    public boolean isCoffeeBreak() {
        return coffeeBreak;
    }

    public void setCoffeeBreak(boolean coffeeBreak) {
        this.coffeeBreak = coffeeBreak;
    }
    
    @Override
    public double calcularTotal(){
        double total = getPrecioBase();
        
        if(salon.equals("Premium")){
            total = total + 100;
            total = total + aforo * 2;
        }
               
        if(materiasIncluidos){
            total = total + 40;
        }
        
        if(coffeeBreak){
            total = total + 25;
        }
        
        return total;
    }

    @Override
    public String mostrarInfo(){
        String info = super.mostrarInfo();
        return "Curso Presencial" + "\n"+ info + "\n"
        + "Mostrar Info: " + Ciudad + "\n"
        + "Aforo: " + aforo + "\n" 
        + "Salon: " + salon + "\n" 
        + "Materiales Incluidos: " + (isMateriasIncluidos() ? "Si" : "No") + "\n" 
        + "CoffeBreak: " + (isCoffeeBreak() ? "Coffe" : "Refrigerio") + "\n" +
          "Total Pagar: " + calcularTotal() + "\n\n";
    }
}
