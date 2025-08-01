import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Nombre del Jugador 1: ");
        Jugador1 j1 = new Jugador1(s.nextLine());

        System.out.print("Nombre del Jugador 2: ");
        Jugador1 j2 = new Jugador1(s.nextLine());

        for (int i = 0; i < 4; i++) {
            System.out.println("Jugador 1 - Pokemon " + (i + 1));
            j1.setPokemon(i, crearPokemon(s));
        }

        for (int i = 0; i < 4; i++) {
            System.out.println("Jugador 2 - Pokemon " + (i + 1));
            j2.setPokemon(i, crearPokemon(s));
        }

        for (int ronda = 0; ronda < 4; ronda++) {
            System.out.println("RONDA " + (ronda + 1));

            System.out.print(j1.getAlias() + " elige Pokemon (0-3): ");
            int idx1 = Integer.parseInt(s.nextLine());
            Pokemon1 p1 = j1.getPokemon(idx1);

            System.out.print(j2.getAlias() + " elige Pokemon (0-3): ");
            int idx2 = Integer.parseInt(s.nextLine());
            Pokemon1 p2 = j2.getPokemon(idx2);

            System.out.print(j1.getAlias() + " ¿Usar habilidad? (si/no): ");
            boolean h1 = s.nextLine().equalsIgnoreCase("si");

            System.out.print(j2.getAlias() + " ¿Usar habilidad? (si/no): ");
            boolean h2 = s.nextLine().equalsIgnoreCase("si");

            Duelo1 d = new Duelo1(p1, p2);
            d.ejecutar(h1, h2);

            int r = d.verResultado();
            if (r == 1) {
                System.out.println(j1.getAlias() + " gana la ronda.");
                j1.sumarPunto();
            } else if (r == 2) {
                System.out.println(j2.getAlias() + " gana la ronda.");
                j2.sumarPunto();
            } else {
                System.out.println("Empate en la ronda.");
            }
        }

        System.out.println("Resultado final:");
        System.out.println(j1.getAlias() + ": " + j1.getPuntos() + " puntos");
        System.out.println(j2.getAlias() + ": " + j2.getPuntos() + " puntos");

        if (j1.getPuntos() > j2.getPuntos()) {
            System.out.println(j1.getAlias() + " es el ganador.");
        } else if (j2.getPuntos() > j1.getPuntos()) {
            System.out.println(j2.getAlias() + " es el ganador.");
        } else {
            System.out.println("Empate general.");
        }
    }

    public static Pokemon1 crearPokemon(Scanner s) {
        System.out.print("Nombre: ");
        String n = s.nextLine();

        System.out.print("Tipo (Fuego, Agua, Planta, Electrico): ");
        String t = s.nextLine();

        System.out.print("Ataque base: ");
        int a = Integer.parseInt(s.nextLine());

        System.out.print("Defensa base: ");
        int d = Integer.parseInt(s.nextLine());

        System.out.print("Nombre de tecnica: ");
        String tec = s.nextLine();

        System.out.print("Tipo de efecto (boost, proteccion, daño directo): ");
        String tipoEf = s.nextLine();

        System.out.print("Intensidad del efecto: ");
        int inten = Integer.parseInt(s.nextLine());

        System.out.print("Probabilidad de activacion (0-100): ");
        int prob = Integer.parseInt(s.nextLine());

        Tecnica1 t1 = new Tecnica1(tec, tipoEf, inten, prob);
        return new Pokemon1(n, t, a, d, t1);
    }
}
