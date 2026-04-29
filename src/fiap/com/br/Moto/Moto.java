package fiap.com.br.Moto;

import fiap.com.br.Veiculo.Veiculo;

public class Moto  extends Veiculo {

    private int cilindradas;

    public Moto(String marca, String placa, int cilindradas) {
        super(marca, placa);
        this.cilindradas = cilindradas;
    }

    public String toString(){
        return super.toString() + " " + cilindradas;
    }
}
