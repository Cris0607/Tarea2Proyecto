public class ListaEnlazada<E> {
    private NodoLista<E> header, tail;
    private int size;

    public ListaEnlazada() {
        this.header = this.tail = null;
        this.size = 0;
    }

    public NodoLista<E> getHeader() {
        return header;
    }

    public void setHeader(NodoLista<E> header) {
        this.header = header;
    }

    public NodoLista<E> getTail() {
        return tail;
    }

    public void setTail(NodoLista<E> tail) {
        this.tail = tail;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return header == null;
    }

    public void add(NodoLista<E> nuevo) {
        if (nuevo == null) return;

        if (isEmpty()) {
            header = tail = nuevo;
        } else {
            tail.setNext(nuevo);
            tail = nuevo;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        NodoLista<E> i = header;

        while (i != null) {
            sb.append(i.getData());
            if (i.getNext() != null) sb.append(", ");
            i = i.getNext();
        }

        sb.append("]");
        return sb.toString();
    }
}
