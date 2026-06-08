package org.example;

public class MaquinaTextil {
    private String estado;

    public MaquinaTextil() {
        this.estado = "Desligada";
    }

    public void ligar() {
        this.estado = "Ligada";
    }

    public void desligar() {
        this.estado = "Desligada";
    }

    public String getEstado() {
        return estado;
    }
}