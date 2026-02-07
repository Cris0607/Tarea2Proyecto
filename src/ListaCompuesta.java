public class ListaCompuesta<E> {
    private NodoCompuesto<E> header, tail;
    private int size;

    public ListaCompuesta() {
        this.header = this.tail = null;
        this.size = 0;
    }

    public NodoCompuesto<E> getHeader() {
        return header;
    }

    public void setHeader(NodoCompuesto<E> header) {
        this.header = header;
    }

    public NodoCompuesto<E> getTail() {
        return tail;
    }

    public void setTail(NodoCompuesto<E> tail) {
        this.tail = tail;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return header == null;
    }

    public void add(NodoCompuesto<E> nuevo) {
        if (nuevo == null) return;

        if (isEmpty()) {
            header = tail = nuevo;
        } else {
            tail.setNext(nuevo);
            tail = nuevo;
        }
        size++;
    }

    public void addToSecondary(NodoCompuesto<E> nodo, NodoLista<E> nuevo) {
        if (nodo == null || nuevo == null) return;
        nodo.getListaSecundaria().add(nuevo);
    }

    public NodoCompuesto<E> searchByNombre(String nombre) {
        for (NodoCompuesto<E> i = header; i != null; i = i.getNext()) {
            if (i.getNombre() != null && i.getNombre().equals(nombre)) {
                return i;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (NodoCompuesto<E> i = header; i != null; i = i.getNext()) {
            sb.append(i.getNombre())
                    .append(" -> ")
                    .append(i.getListaSecundaria())
                    .append("\n");
        }
        return sb.toString();
    }
}
