package fiap.com.br.Veiculo;

public abstract class Veiculo {

    private String marca;
    private String placa;

    public Veiculo(String marca, String placa) {
        this.placa = placa;
        this.marca = marca;
    }

    public String toString(){
        return placa + " " + marca;
    }
}
