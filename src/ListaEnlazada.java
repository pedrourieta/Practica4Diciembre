public class ListaEnlazada {
    Node cabeza;

    public void insertarInicio(int dato) {
        Node nuevo = new Node(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public void insertarFinal(int dato) {
        Node nuevo = new Node(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Node aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public void mostrar() {
        Node aux = cabeza;
        while (aux != null) {
            System.out.print(aux.dato + " ");
            aux = aux.siguiente;
        }
        System.out.println();
    }

    public int contar() {
        int total = 0;
        Node aux = cabeza;
        while (aux != null) {
            total++;
            aux = aux.siguiente;
        }
        return total;
    }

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

    public int mayor() {
        int mayor = cabeza.dato;
        Node aux = cabeza;
        while (aux != null) {
            if (aux.dato > mayor) {
                mayor = aux.dato;
            }
            aux = aux.siguiente;
        }
        return mayor;
    }
}
