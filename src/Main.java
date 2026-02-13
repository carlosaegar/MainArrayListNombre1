import java.util.ArrayList;

public class MainArrayListNombre {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();

        //  Añadir
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("Jose");
        nombres.add("PAco");

        System.out.println("--- Lista inicial ---");
        mostrarLista(nombres);

        // Eliminar
        nombres.remove("Carlos");

        System.out.println("\n--- Después de eliminar a 'Carlos' ---");

        //Mostraros
        mostrarLista(nombres);
    }


    public static void mostrarLista(ArrayList<String> lista) {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            for (String nombre : lista) {
                System.out.println("- " + nombre);
            }
        }
    }
}
