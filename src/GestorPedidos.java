import java.util.ArrayList;

public class GestorPedidos {

    private ArrayList<ItemMenu> listaPedidos = new ArrayList<>();
    double valorTotal;

    public GestorPedidos() {
    }

    public ArrayList<ItemMenu> getListaPedidos() {
        return listaPedidos;
    }

    public void setListaPedidos(ArrayList<ItemMenu> listaPedidos) {
        this.listaPedidos = listaPedidos;
    }

    public void agregarItem(ItemMenu item){
        listaPedidos.add(item);
    }

    public String mostrarDetallesItems(){
        String resultado = "";
        for (int i = 0; i < listaPedidos.size(); i++) {
            resultado += "\n" + listaPedidos.get(i).obtenerDetalles();

        }
        return resultado;
    }

    public double calcularValorTotal(){
        if(listaPedidos.isEmpty()){
            return 0;
        }
        for (int i = 0; i < listaPedidos.size(); i++) {
            valorTotal+=  listaPedidos.get(i).getPrecio();
        }
        return valorTotal;
    }
}
