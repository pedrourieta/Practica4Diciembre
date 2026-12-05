public class Ejercicio3 {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarFinal(25);
        lista.insertarFinal(60);
        lista.insertarFinal(15);
        lista.insertarFinal(40);
        lista.mostrar();
        System.out.println("El mayor es " + lista.mayor());
    }
}
