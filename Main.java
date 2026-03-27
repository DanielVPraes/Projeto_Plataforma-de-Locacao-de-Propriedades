import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

//Daniel Vítor Praes – 10734904
//Miguel Trezza Ferreira – 10734908
//Gabriel Henrique Bandeira da Silva – 10748004
//Filipe Mizael Miranda Oliveira – 10748000
//Lucas dos Santos Manoel Sperandio Locateli - 10734907

public class Main {
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    private static ArrayList<Propriedade> listaPropriedades = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
        int escolha;
        do {
            System.out.println("\n");
            System.out.println("\n Plataforma de Locação: ");
            System.out.println("1 Entrar como Proprietário");
            System.out.println("2 Entrar como Cliente");
            System.out.println("3 Listar Usuários");
            System.out.println("4 Listar Propriedades");
            System.out.println("0 Sair");
            System.out.print("Escolha: ");
            escolha = input.nextInt();
            input.nextLine();

            switch (escolha) {
                case 1:
                    menuProprietario();
                    break;
                case 2:
                    menuCliente();
                    break;
                case 3:
                    listarUsuarios();
                    break;
                case 4:
                    listarPropriedades();
                    break;
                case 0:
                    System.out.println("Encerrado");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (escolha != 0);
    }

//menu

    public static void menuProprietario() {
        Proprietario proprietario1 = null;
        for (Usuario usuario : listaUsuarios) {
            if (usuario instanceof Proprietario) {
                proprietario1 = (Proprietario) usuario;
                break;
            }
        }

        if (proprietario1 == null) {
            System.out.println("Nenhum proprietário cadastrado");
            return;
        }

        int escolha;
        do {
            System.out.println("\n Menu Proprietário: ");
            System.out.println("1 Cadastrar Propriedade");
            System.out.println("2 Listar Minhas Propriedades");
            System.out.println("3 Listar Minhas Propriedades Alugadas");
            System.out.println("0 Voltar");
            System.out.print("Escolha: ");
            escolha = input.nextInt();
            input.nextLine();

            switch (escolha) {
                case 1:
                    cadastrarPropriedade(proprietario1);
                    break;
                case 2:
                    proprietario1.listarPropriedades();
                    break;
                case 3:
                    proprietario1.listarPropriedadesAlugadas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (escolha != 0);
    }

    public static void menuCliente() {
        Cliente cliente1 = null;
        for (Usuario usuario : listaUsuarios) {
            if (usuario instanceof Cliente) {
                cliente1 = (Cliente) usuario;
                break;
            }
        }

        if (cliente1 == null) {
            System.out.println("Nenhum cliente cadastrado");
            return;
        }

        int escolha;
        do {
            System.out.println("\n Menu Cliente: ");
            System.out.println("1 Listar Propriedades Disponíveis");
            System.out.println("2 Fazer Reserva");
            System.out.println("3 Minhas Reservas");
            System.out.println("0 Voltar");
            System.out.print("Escolha: ");
            escolha = input.nextInt();
            input.nextLine();

            switch (escolha) {
                case 1:
                    listarPropriedadesDisponiveis();
                    break;
                case 2:
                    realizarReserva(cliente1);
                    break;
                case 3:
                    cliente1.listarReservas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 0);
    }

//listas

    public static void listarUsuarios() {
        System.out.println("\n Lista de Usuários: ");
        for (Usuario u : listaUsuarios) {
            u.imprimirDados();
        }
    }

    public static void listarPropriedades() {
        System.out.println("\n Todas as Propriedades: ");
        for (Propriedade p : listaPropriedades) {
            p.imprimirDados();
            System.out.println("\n");
        }
    }

    public static void listarPropriedadesDisponiveis() {
        System.out.println("\n Propriedades Disponíveis: ");
        for (Propriedade p : listaPropriedades) {
            if (p.isDisponivel()) {
                p.imprimirDados();
                System.out.println("\n");
            }
        }
    }

// cadastros

    public static void cadastrarPropriedade(Proprietario p) {
        System.out.println("\n Cadastro de Propriedades: ");
        System.out.println("Tipo 1-Casa , 2-Apartamento , 3-Sítio: ");
        int tipo = input.nextInt(); input.nextLine();

        System.out.print("Título: ");
        String titulo = input.nextLine();
        System.out.print("Descrição: ");
        String desc = input.nextLine();
        System.out.print("Localização: ");
        String loc = input.nextLine();
        System.out.print("Capacidade: ");
        int cap = input.nextInt();
        System.out.print("Preço por noite: ");
        double preco = input.nextDouble();
        input.nextLine();

        Propriedade prop = null;

        if (tipo == 1) {
            System.out.print("Piscina? (true,false): ");
            boolean piscina = input.nextBoolean();
            System.out.print("Preço per capta: ");
            double ppp = input.nextDouble();
            prop = new Casa(titulo, desc, loc, cap, preco, p, piscina, ppp);

        } else if (tipo == 2) {
            System.out.print("Andar: ");
            int andar = input.nextInt();
            System.out.print("Taxa: ");
            double taxa = input.nextDouble();
            prop = new Apartamento(titulo, desc, loc, cap, preco, p, andar, taxa);

        } else if (tipo == 3) {
            System.out.print("Área total m²: ");
            double area = input.nextDouble();
            prop = new Sitio(titulo, desc, loc, cap, preco, p, area);

        } else {
            System.out.println("Tipo inválido");
            return;
        }

        p.cadastrarPropriedade(prop);
        listaPropriedades.add(prop);

        System.out.println("Propriedade cadastrada");
    }

//reserva
public static void realizarReserva(Cliente c) {

    listarPropriedadesDisponiveis();

    System.out.print("Digite o título da propriedade: ");

    String titulo = input.nextLine();

    Propriedade escolhida = null;

    for (Propriedade p : listaPropriedades) {
        if (p.titulo.equalsIgnoreCase(titulo) && p.isDisponivel()) {
            escolhida = p;
            break;
        }

    }

    if (escolhida == null) {
        System.out.println("Propriedade não encontrada ou indisponível");
        return;
    }

    System.out.println("Digite as datas: ");

    System.out.print("Dia do check-in: ");
    int diaCheckIn = input.nextInt();
    System.out.print("Mês do check-in: ");
    int mesCheckIn = input.nextInt();
    System.out.print("Ano do check-in: ");
    int anoCheckIn = input.nextInt();

    System.out.print("Dia do check-out: ");
    int diaCheckOut = input.nextInt();
    System.out.print("Mês do check-out: ");
    int mesCheckOut = input.nextInt();
    System.out.print("Ano do check-out: ");
    int anoCheckOut = input.nextInt();
    input.nextLine();

    Calendar calendarioIn = Calendar.getInstance();
    calendarioIn.set(anoCheckIn, mesCheckIn - 1, diaCheckIn);
    Date checkIn = calendarioIn.getTime();

    Calendar calendarioOut = Calendar.getInstance();
    calendarioOut.set(anoCheckOut, mesCheckOut - 1, diaCheckOut);
    Date checkOut = calendarioOut.getTime();
    int diferenca = (int) ((checkOut.getTime() - checkIn.getTime()) / (1000 * 60 * 60 * 24));
    System.out.println("Valor total da reserva: "+ escolhida.calcularPrecoTotal(diferenca) + " reais");
    c.realizarReserva(escolhida, checkIn, checkOut);
}


    public static void inicio() {
        Proprietario p1 = new Proprietario("matheus", "math@gmail.com", "123");
        Cliente c1 = new Cliente("laura", "lau@gmail.com", "456");

        Casa casa = new Casa("Sobradinho", "Sobrado com piscina", "Jandira",
                8, 250, p1, true, 2);

        Apartamento apt = new Apartamento("Apto Vintage", "Bem Arejado", "São Paulo",
                7, 300, p1, 5, 30);

        Sitio sitio = new Sitio("Sítio familiar", "Espaçoso e aconchegante", "Interior",
                20, 500, p1, 3000);

        p1.cadastrarPropriedade(casa);
        p1.cadastrarPropriedade(apt);
        p1.cadastrarPropriedade(sitio);

        listaUsuarios.add(p1);
        listaUsuarios.add(c1);

        listaPropriedades.add(casa);
        listaPropriedades.add(apt);
        listaPropriedades.add(sitio);
    }
}
