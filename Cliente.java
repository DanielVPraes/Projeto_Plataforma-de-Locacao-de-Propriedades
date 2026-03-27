import java.util.ArrayList;
import java.util.Date;

public class Cliente extends Usuario {

    private ArrayList<Reserva> reservasRealizadas;

    public Cliente(String nome, String email, String senha) {
        super(nome, email, senha);
        this.reservasRealizadas = new ArrayList<>();
    }

    public void realizarReserva(Propriedade p, Date checkIn, Date checkOut) {
        if (!p.isDisponivel()) {
            System.out.println("Propriedade indisponível");
            return;
        }

        Reserva r = new Reserva(p, this, checkIn, checkOut);

        reservasRealizadas.add(r);
        p.setDisponivel(false);
        
        System.out.println("Reserva realizada");
    }

    public void listarReservas() {
        if (reservasRealizadas.isEmpty()) {
            System.out.println("Nenhuma reserva realizada");
            return;
        }
        for (Reserva r : reservasRealizadas) {
            r.imprimirDados();
        }
    }

    @Override
    public void imprimirDados() {
        System.out.println("Cliente: " + nome + " | Email: " + email);
    }
}

