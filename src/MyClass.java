public class MyClass {
    public static void main(String[] args) {

        ListaCompuesta<String> LC = new ListaCompuesta<>();

        NodoCompuesto<String> compras = new NodoCompuesto<>("Compras");
        NodoCompuesto<String> tareas = new NodoCompuesto<>("Tareas");

        LC.add(compras);
        LC.add(tareas);

        LC.addToSecondary(compras, new NodoLista<>("Pan"));
        LC.addToSecondary(compras, new NodoLista<>("Leche"));
        LC.addToSecondary(compras, new NodoLista<>("Huevos"));

        LC.addToSecondary(tareas, new NodoLista<>("Estudiar"));
        LC.addToSecondary(tareas, new NodoLista<>("Hacer deberes"));

        System.out.println(LC);

        NodoCompuesto<String> buscado = LC.searchByNombre("Compras");
        if (buscado != null) {
            LC.addToSecondary(buscado, new NodoLista<>("Café"));
        }

        System.out.println(LC);
    }
}
