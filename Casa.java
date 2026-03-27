public class Casa extends Propriedade {

    private boolean possuiPiscina;
    private double precoPorPessoa;

    public Casa(String titulo, String descricao, String localizacao, int capacidade,
    double precoNoite, Proprietario proprietario,boolean possuiPiscina, double precoPorPessoa) {

        super(titulo, descricao, localizacao, capacidade, precoNoite, proprietario);
        this.possuiPiscina = possuiPiscina;
        this.precoPorPessoa = precoPorPessoa;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Casa: " + titulo);
        System.out.println("Descrição: " + descricao);
        System.out.println("Localização: " + localizacao);
        System.out.println("Piscina: " + (possuiPiscina ? "Sim" : "Não"));
        System.out.println("Preço por noite: " + precoNoite);
    }

    @Override
    public double calcularPrecoTotal(int dias) {
        return precoNoite * precoPorPessoa * dias;
    }
}
