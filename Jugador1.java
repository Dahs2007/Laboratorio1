public class Jugador1 {
    private String alias;
    private Pokemon1[] pokemones;
    private int puntos;

    public Jugador1(String alias) {
        this.alias = alias;
        this.pokemones = new Pokemon1[4];
        this.puntos = 0;
    }

    public void setPokemon(int index, Pokemon1 p) {
        if (index >= 0 && index < 4) {
            pokemones[index] = p;
        }
    }

    public Pokemon1 getPokemon(int index) {
        if (index >= 0 && index < 4) {
            return pokemones[index];
        }
        return null;
    }

    public void sumarPunto() {
        puntos++;
    }

    public int getPuntos() {
        return puntos;
    }

    public String getAlias() {
        return alias;
    }
}
