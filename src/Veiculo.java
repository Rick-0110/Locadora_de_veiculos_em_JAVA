public class Veiculo {
    private String marca;
    private String modelo;
   private int ano;
    private double valorDiario;

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getValorDiario() {
        return valorDiario;
    }

    public void setValorDiario(double valorDiario) {
        this.valorDiario = valorDiario;
    }

    public Veiculo(String marca, String modelo, int ano, double valorDiario) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorDiario = valorDiario;
    }


    public double calcularAluguel(int dias){
        return valorDiario*dias;
    }
    @Override
    public String toString(){
       return "Marca: "+ marca +
               "| Modelo: " + modelo +
               "| Ano: " + ano +
               "| Valor diário: " + valorDiario;

    }

}
