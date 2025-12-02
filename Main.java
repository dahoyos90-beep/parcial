public class Main {

    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos();

        PlatoComida comida1 = new PlatoComida("P01", "Pizza", 18000, false);
        PlatoComida comida2 = new PlatoComida("P02", "Ensalada", 14000, true);

        Bebida bebida1 = new Bebida("B01", "Gaseosa", 4000, 350);
        Bebida bebida2 = new Bebida("B02", "Jugo", 5000, 400);

        gestor.agregarItem(comida1);
        gestor.agregarItem(comida2);
        gestor.agregarItem(bebida1);
        gestor.agregarItem(bebida2);

        double total = 0;

        System.out.println("PEDIDO REALIZADO:");
        System.out.println("----------------");

        for (ItemMenu item : gestor.getLista()) {
            System.out.println(item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println("----------------");
        System.out.println("TOTAL A PAGAR: $" + total);
    }
}