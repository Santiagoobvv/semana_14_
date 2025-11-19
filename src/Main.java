public class Main {

    // ===== Clase Nodo =====
    static class Nodo {
        int dato;
        Nodo siguiente;

        Nodo(int dato) {
            this.dato = dato;
        }
    }

    // ===== Clase Lista =====
    static class Lista {
        Nodo cabeza;

        // Insertar manteniendo orden ascendente
        void insertar(int dato) {
            Nodo nuevo = new Nodo(dato);

            if (cabeza == null || dato < cabeza.dato) {
                nuevo.siguiente = cabeza;
                cabeza = nuevo;
                return;
            }

            Nodo actual = cabeza;
            while (actual.siguiente != null && actual.siguiente.dato < dato) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }

        // Mostrar lista
        void mostrar() {
            Nodo aux = cabeza;
            while (aux != null) {
                System.out.print(aux.dato + " -> ");
                aux = aux.siguiente;
            }
            System.out.println("null");
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        Lista lista = new Lista();

        lista.insertar(10);
        lista.insertar(3);
        lista.insertar(15);
        lista.insertar(1);

        lista.mostrar();  // Salida: 1 -> 3 -> 10 -> 15 -> null
    }
}

