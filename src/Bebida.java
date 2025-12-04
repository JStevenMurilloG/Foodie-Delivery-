public class Bebida extends ItemMenu{

    private int volumenMl;

    public Bebida(String id, String nombre, double precio, int volumenMl) {
        super(id, nombre, precio);
        this.volumenMl = volumenMl;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        this.volumenMl = volumenMl;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + ", volumenMl=" + volumenMl;
    }
}
