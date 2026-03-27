public class Sitio extends Propriedade {
    private double areaTotal;

    public Sitio(String titulo, String descricao, String localizacao, int capacidade,double precoNoite, Proprietario proprietario, double areaTotal) {
        super(titulo, descricao, localizacao, capacidade, precoNoite, proprietario);
        this.areaTotal = areaTotal;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Sítio: " + titulo);
        System.out.println("Área Total: " + areaTotal);
        System.out.println("Preço por noite: " + precoNoite);
    }

    @Override
    public double calcularPrecoTotal(int dias) {
        return precoNoite * dias;
    }
}
