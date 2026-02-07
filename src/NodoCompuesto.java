public class NodoCompuesto<E> {
    private String nombre;
    private NodoCompuesto<E> next;
    private ListaEnlazada<E> listaSecundaria;

    public NodoCompuesto(String nombre) {
        this.nombre = nombre;
        this.next = null;
        this.listaSecundaria = new ListaEnlazada<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public NodoCompuesto<E> getNext() {
        return next;
    }

    public void setNext(NodoCompuesto<E> next) {
        this.next = next;
    }

    public ListaEnlazada<E> getListaSecundaria() {
        return listaSecundaria;
    }

    public void setListaSecundaria(ListaEnlazada<E> listaSecundaria) {
        this.listaSecundaria = listaSecundaria;
    }
}
