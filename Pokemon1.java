public class Pokemon1 {
    private String nombre;
    private String tipo;
    private int ataqueBase;
    private int defensaBase;
    private Tecnica1 tecnica;
    private boolean active;
    private int buffTemporal;

    public Pokemon1(String nombre, String tipo, int ataqueBase, int defensaBase, Tecnica1 tecnica) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataqueBase = ataqueBase;
        this.defensaBase = defensaBase;
        this.tecnica = tecnica;
        this.active = false;
        this.buffTemporal = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaqueTotal() {
        return ataqueBase + buffTemporal;
    }

    public int getDefensaBase() {
        return defensaBase;
    }

    public void setDefensaBase(int valor) {
        defensaBase = valor;
    }

    public Tecnica1 getTecnica() {
        return tecnica;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean estado) {
        active = estado;
    }

    public int getBuffTemporal() {
        return buffTemporal;
    }

    public void setBuffTemporal(int valor) {
        buffTemporal = valor;
    }
}
