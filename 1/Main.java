class Nodo {
    int valor;
    Nodo izquierda;
    Nodo derecha;

    public Nodo(int v) {
        valor = v;
    }
}

class ArbolBST {
    Nodo raiz;
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izquierda = insertarRec(actual.izquierda, valor);
        } else if (valor > actual.valor) { 
            actual.derecha = insertarRec(actual.derecha, valor);
        }

        return actual;
    }

    public void inOrder() {
        inOrderRec(raiz);
        System.out.println();
    }

    private void inOrderRec(Nodo actual) {
        if (actual != null) {
            inOrderRec(actual.izquierda);
            System.out.print(actual.valor + " ");
            inOrderRec(actual.derecha);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();

        int[] A = {10, 43, 24, -10, 54, 0, 23, 82, 43};

        for (int v : A) {
            arbol.insertar(v);
        }

        System.out.println("Árbol (In-Order):");
        arbol.inOrder();
    }
}
