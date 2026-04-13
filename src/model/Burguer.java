package model;

import java.util.ArrayList;
import java.util.List;

public class Burguer {
    private String pan;
    private String carne;
    private List<String> ingredientes = new ArrayList<>();
    private String salsa;
    private double precio;

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getSalsa() {
        return salsa;
    }

    public void setSalsa(String salsa) {
        this.salsa = salsa;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String descripcion() {
        return "Pan: " + pan +
                ", Carne: " + carne +
                ", Ingredientes: " + ingredientes +
                ", Salsa: " + salsa +
                ", Precio: " + precio;
    }
}
