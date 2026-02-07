public class NodoLista<E> {
    private E data;
    private NodoLista<E> next;

    public NodoLista(E data) {
        this.data = data;
        this.next = null;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }

    public NodoLista<E> getNext() {
        return next;
    }

    public void setNext(NodoLista<E> next) {
        this.next = next;
    }
}
