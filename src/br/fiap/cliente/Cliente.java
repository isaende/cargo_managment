package br.fiap.cliente;

public class Cliente {
    private int cnpj;
    private  String cliente;

    public Cliente(int cnpj, String cliente) {
        this.cnpj = cnpj;
        this.cliente = cliente;
    }

    //fazer o get para retornar um valor, sem alterar
    public String getCliente(){
        return cliente;
    }

    //fazer o set para alterar o valor da variável
    public void setCliente(String cliente){
        this.cliente = cliente;
    }

    public String getDados(){
        String aux = "";

        aux += "CNPJ: " + cnpj + "\n";
        aux += "Cliente: " + cliente;

        return aux;
    }

}
