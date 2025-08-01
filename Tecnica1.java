import java.util.Random;

public class Tecnica1 {
    private String titulo;
    private String tipoEfecto;
    private int intensidad;
    private int chanceActivacion;

    public Tecnica1(String titulo, String tipoEfecto, int intensidad, int chanceActivacion) {
        this.titulo = titulo;
        this.tipoEfecto = tipoEfecto;
        this.intensidad = intensidad;
        this.chanceActivacion = chanceActivacion;
    }

    public boolean intentarActivacion() {
        Random r = new Random();
        int n = r.nextInt(101);
        return n <= chanceActivacion;
    }

    public void aplicarEfecto(Pokemon1 propio, Pokemon1 enemigo) {
        if (tipoEfecto.equals("boost")) {
            propio.setBuffTemporal(intensidad);
        } else if (tipoEfecto.equals("proteccion")) {
            propio.setDefensaBase(propio.getDefensaBase() + intensidad);
        } else if (tipoEfecto.equals("daño_directo")) {
            enemigo.setBuffTemporal(enemigo.getBuffTemporal() - intensidad);
        }
    }

    public String getTitulo() {
        return titulo;
    }
}
