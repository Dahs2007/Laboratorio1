public class Duelo1 {
    private Pokemon1 uno;
    private Pokemon1 dos;
    private int resultado;

    public Duelo1(Pokemon1 uno, Pokemon1 dos) {
        this.uno = uno;
        this.dos = dos;
        resultado = 0;
    }

    private int calcularTipo(String tipoA, String tipoB) {
        if (tipoA.equals("Fuego") && tipoB.equals("Planta")) return 20;
        if (tipoA.equals("Planta") && tipoB.equals("Agua")) return 20;
        if (tipoA.equals("Agua") && tipoB.equals("Fuego")) return 20;
        if (tipoA.equals("Electrico") && tipoB.equals("Agua")) return 20;

        if (tipoA.equals("Fuego") && tipoB.equals("Agua")) return -10;
        if (tipoA.equals("Agua") && tipoB.equals("Planta")) return -10;
        if (tipoA.equals("Planta") && tipoB.equals("Fuego")) return -10;
        if (tipoA.equals("Agua") && tipoB.equals("Electrico")) return -10;

        return 0;
    }

    public void ejecutar(boolean usarHab1, boolean usarHab2) {
        if (usarHab1 && uno.getTecnica().intentarActivacion()) {
            uno.getTecnica().aplicarEfecto(uno, dos);
        }
        if (usarHab2 && dos.getTecnica().intentarActivacion()) {
            dos.getTecnica().aplicarEfecto(dos, uno);
        }

        int poder1 = uno.getAtaqueTotal() + calcularTipo(uno.getTipo(), dos.getTipo());
        int poder2 = dos.getAtaqueTotal() + calcularTipo(dos.getTipo(), uno.getTipo());

        if (poder1 > poder2) resultado = 1;
        else if (poder2 > poder1) resultado = 2;
        else resultado = 0;
    }

    public int verResultado() {
        return resultado;
    }
}
