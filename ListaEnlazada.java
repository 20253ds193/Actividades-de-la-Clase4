public class ListaEnlazada {
    Node cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void insertarInicio(int dato) {
        Node nuevo = new Node(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public void insertarFinal(int dato) {
        Node nuevo = new Node(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Node aux = cabeza;
        while (aux.siguiente != null) {
            aux = aux.siguiente;
        }
        aux.siguiente = nuevo;
    }

    public void mostrar() {
        Node aux = cabeza;
        while (aux != null) {
            System.out.print(aux.dato + " ");
            aux = aux.siguiente;
        }
        System.out.println();
    }

    // 1. Contar nodos
    public int contar() {
        int contador = 0;
        Node aux = cabeza;
        while (aux != null) {
            contador++;
            aux = aux.siguiente;
        }
        return contador;
    }

    // 2. Buscar elemento
    public boolean buscar(int dato) {
        Node aux = cabeza;
        while (aux != null) {
            if (aux.dato == dato) {
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    // 3. El dato mayor
    public int mayor() {
        int max = cabeza.dato;
        Node aux = cabeza;
        while (aux != null) {
            if (aux.dato > max) {
                max = aux.dato;
            }
            aux = aux.siguiente;
        }
        return max;
    }
}