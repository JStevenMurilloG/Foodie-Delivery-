public class PlatoComida  extends ItemMenu{

    private boolean esVegetariano;

    public PlatoComida(String id, String nombre, double precio, boolean esVegetariano) {
        super(id, nombre, precio);
        this.esVegetariano = esVegetariano;
    }

    public boolean isEsVegetariano() {
        return esVegetariano;
    }

    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }

    @Override
    public String obtenerDetalles() {
        String infoVegetariano;
        if(this.esVegetariano){
            infoVegetariano = "Plato Vegetariano";
        }else {
        infoVegetariano = "Plato no vegetariano";
        }
        return super.obtenerDetalles() + " " + infoVegetariano;
    }
}
