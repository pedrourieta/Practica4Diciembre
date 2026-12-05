public class Ejercicio2 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarInicio(30);
        lista.insertarInicio(20);
        lista.insertarInicio(10);
        lista.insertarFinal(40);
        lista.mostrar();
        if (lista.buscar(30)) {
            System.out.println("El 30 si esta");
        } else {
            System.out.println("El 30 no esta");
        }
        if (lista.buscar(99)) {
            System.out.println("El 99 si esta");
        } else {
            System.out.println("El 99 no esta");
        }
    }
}
