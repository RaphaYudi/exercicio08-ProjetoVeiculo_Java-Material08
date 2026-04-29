package fiap.com.br.Main;

import fiap.com.br.Carro.Carro;
import fiap.com.br.Moto.Moto;
import fiap.com.br.Veiculo.Veiculo;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Veiculo> Lista = new ArrayList<>();

        Lista.add(new Carro("BMW","XXXX",4));
        Lista.add(new Moto("Yamaha","yyyy",1200));
        Lista.add(new Carro("Mitsubishi","XXXX",4));
        Lista.add(new Moto("Honda","yyyy",1500));

        for (Veiculo veiculo : Lista) {
            System.out.println(veiculo);
        }
    }
}
