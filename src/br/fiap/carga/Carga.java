package br.fiap.carga;

import br.fiap.cliente.Cliente;

import java.util.Random;

public class Carga {
    private int id;
    private double peso;
    private String destino;
    private Cliente cliente;

    public Carga(String destino, Cliente cliente) {
        Random random = new Random();
        this.id = random.nextInt(1000, 9999);
        this.destino = destino;
        this.cliente = cliente;
        this.peso = random.nextDouble(1000, 5000);
    }

    public int getId() {
        return id;
    }

    public double getPeso(){
        return peso;
    }

    public String getDestino(){
        return destino;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDados(){
        String aux = "";

        aux += "ID: " + id + "\n";
        aux += "Destino: " + destino + "\n";
        aux += "Peso: " + peso + "kg\n";
        aux += "Cliente: " + cliente.getDados() ;

        return aux;
    }

}
