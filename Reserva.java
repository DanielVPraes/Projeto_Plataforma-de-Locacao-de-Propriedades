import java.util.Date;

public class Reserva {
    private Propriedade propriedade;
    private Cliente cliente;
    private Date checkIn;
    private Date checkOut;
    private double custoTotal;

    public Reserva(Propriedade propriedade, Cliente cliente,Date checkIn, Date checkOut) {
        this.propriedade = propriedade;
        this.cliente = cliente;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        long diferençaEmMs = checkOut.getTime() - checkIn.getTime();
        int dias = (int) (diferençaEmMs / (1000 * 60 * 60 * 24));
        this.custoTotal = propriedade.calcularPrecoTotal(dias);
    }

    public void imprimirDados() {
        System.out.println("Reserva de " + cliente.getNome());
        System.out.println("Propriedade: " + propriedade.titulo);
        System.out.println("Check-in: " + checkIn);
        System.out.println("Check-out: " + checkOut);
        System.out.println("Custo Total: " + custoTotal);
    }
}
