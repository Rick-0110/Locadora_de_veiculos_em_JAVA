public class Carro extends Veiculo {
    private int portas;

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    public Carro(String marca, String modelo, int ano, double valorDiario, int portas) {
        super(marca, modelo, ano, valorDiario);
        this.portas = portas;
    }

@Override
  public double calcularAluguel(int dias){
    double valorBase = super.calcularAluguel(dias);
    double taxaSeguro = 50.0;
    return valorBase + taxaSeguro;
  }

  @Override
  public String toString(){
        return super.toString() + "| portas: " + portas;
  }

}
