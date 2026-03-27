import java.util.ArrayList;

public class Proprietario extends Usuario {

    private ArrayList<Propriedade> propriedades;

    public Proprietario(String nome, String email, String senha) {
        super(nome, email, senha);
        this.propriedades = new ArrayList<>();
    }

    public ArrayList<Propriedade> getPropriedades() {
        return propriedades;
    }

    public void cadastrarPropriedade(Propriedade p) {
        propriedades.add(p);
    }

    public void listarPropriedades() {
        if (propriedades.isEmpty()) {
            System.out.println("Nenhuma propriedade cadastrada");
        } else {
            for (Propriedade p : propriedades) {
                p.imprimirDados();
                System.out.println("\n");
            }
        }
    }

    public void listarPropriedadesAlugadas() {
        for (Propriedade p : propriedades) {
            if (!p.isDisponivel()) {
                p.imprimirDados();
                System.out.println("\n");
            }
        }
    }

    @Override
    public void imprimirDados() {
        System.out.println("Proprietário: " + nome + " | Email: " + email);
    }
}
