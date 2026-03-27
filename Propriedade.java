public abstract class Propriedade {
    protected boolean disponivel;
    protected String titulo;
    protected String descricao;
    protected String localizacao;
    protected int capacidade;
    protected double precoNoite;
    protected Proprietario proprietario;

    public Propriedade(String titulo, String descricao, String localizacao,int capacidade, double precoNoite, Proprietario proprietario) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.capacidade = capacidade;
        this.precoNoite = precoNoite;
        this.proprietario = proprietario;
        this.disponivel = true;
    }

    public boolean isDisponivel() {
         return disponivel; 
    }
    public void setDisponivel(boolean disponivel) {
         this.disponivel = disponivel; 
    }

    public abstract void imprimirDados();
    public abstract double calcularPrecoTotal(int dias);
}

