package fiap.com.br.Carro;

import fiap.com.br.Veiculo.Veiculo;

public class Carro extends Veiculo {

    private int numeroPortas;

    public Carro(String marca, String placa, int numeroPortas) {
        super(marca, placa);
        this.numeroPortas = numeroPortas;
    }

    public String toString(){
        return super.toString() + " " + numeroPortas;
    }
}

