import java.util.ArrayList;

public class GestorPedidos {

    private ArrayList<ItemMenu> lista;

    public GestorPedidos() {
        lista = new ArrayList<>();
    }

    public void agregarItem(ItemMenu item) {
        lista.add(item);
    }

    public ArrayList<ItemMenu> getLista() {
        return lista;
    }
}