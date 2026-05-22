package br.fiap.util;
import br.fiap.carga.Carga;
import br.fiap.cliente.Cliente;
import br.fiap.viagem.Viagem;

import static javax.swing.JOptionPane.*;
import static java.lang.Integer.parseInt;

public class Util {

    private Viagem viagem = new Viagem();

    public void menu(){
        int opcao = 0;

        String aux = "--- Gerenciamento de Cargas ---\n";
        aux += "[1] - Reservar carga: \n";
        aux += "[2] - Pesquisar carga: \n";
        aux += "[3] - Exibir as reservas: \n";
        aux += "[4] - Capacidade reservada: \n";
        aux += "[5] - Cancelar: \n";
        aux += "[6] - Finalizar: \n";


        do {

            opcao = parseInt(showInputDialog(aux));

        switch (opcao){
            case 1:
                reservarCarga();
                break;

            case 2:
                pesquisarCarga();
                break;

            case 3:
                exibirReservas();
                break;

            case 4:
                capacidadeReserva();
                break;

            case 5:
                cancelar();
                break;

            case 6:
                showMessageDialog(null, "Obrigado. :)");

            default:
                showMessageDialog(null, "Opção inválida");
        }

        } while (opcao != 6);
    }



    private void reservarCarga(){
        int cnpj;
        String nomeCliente;
        String destino;

        nomeCliente = showInputDialog("Digite o nome do cliente: ");

        cnpj = parseInt(showInputDialog("Digite o CNPJ do cliente: "));

        destino = showInputDialog("Digite o local de destino: ");

        Cliente cliente = new Cliente(cnpj, nomeCliente);

        Carga carga = new Carga(destino, cliente);

        if (viagem.reservar(carga)){
            showMessageDialog(null,"Carga reservada com sucesso!");
        } else {
            showMessageDialog(null,"Erro ao reservar a carga. ");
        }

    }

    private void pesquisarCarga() {
        int id = parseInt(showInputDialog("Digite o ID da carga: "));

        Carga carga = viagem.pesquisar(id);

        if (carga == null){
            showMessageDialog(null, "Carga não encontrada no sistema. ");
        } else {
            showMessageDialog(null, carga.getDados());
        }

    }

    private void pesquisarId(){
        int id = parseInt(showInputDialog("Digite o ID da carga: "));

        for (int i = 0; i < viagem.getIndex(); i++){
            showMessageDialog(null,viagem.getDados());
        }
    }

    private void exibirReservas() {
        showMessageDialog(null, viagem.getDados());
    }

    private void capacidadeReserva() {



    }

    private void cancelar() {
        int id = parseInt(showInputDialog("ID para busca"));
        if(viagem.cancelar(id)){
            showMessageDialog(null, "Carga cancelada com sucesso. ");
        } else{
            showMessageDialog(null, "Erro ao cancelar a carga. ");
        }

    }



}
