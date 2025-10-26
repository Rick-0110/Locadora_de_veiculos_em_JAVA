public class Moto extends Veiculo {
    private int cilindradas;

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public Moto(String marca, String modelo, int ano, double valorDiario, int cilindradas) {
        super(marca, modelo, ano, valorDiario);
        this.cilindradas = cilindradas;
    }

    @Override
    public double calcularAluguel(int dias){
        double total = super.calcularAluguel(dias);
        total += 50.0;
       total = total * 0.9;
        return total;
    }


    @Override
    public String toString(){
        return super.toString() + "| Cilindradas: " + cilindradas;
    }


}
