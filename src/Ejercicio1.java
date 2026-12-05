public class Ejercicio1 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarFinal(7);
        lista.insertarFinal(14);
        lista.insertarFinal(21);
        lista.insertarFinal(28);
        lista.insertarFinal(35);
        lista.mostrar();
        System.out.println("Total de nodos: " + lista.contar());
    }
}
