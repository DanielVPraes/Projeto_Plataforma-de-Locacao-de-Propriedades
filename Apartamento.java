public class Apartamento extends Propriedade {

    private int andar;
    private double taxa;

    public Apartamento(String titulo, String descricao, String localizacao, int capacidade,double precoNoite, Proprietario proprietario,int andar, double taxa) {
        super(titulo, descricao, localizacao, capacidade, precoNoite, proprietario);
        this.andar = andar;
        this.taxa = taxa;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Apartamento: " + titulo);
        System.out.println("Andar: " + andar);
        System.out.println("Preço por noite: " + precoNoite);
    }

    @Override
    public double calcularPrecoTotal(int dias) {
        return taxa + (precoNoite * dias);
    }
}

