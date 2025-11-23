
package com.mycompany.dos;

public class ArbolBST {
    class Nodo {
        int valor;
        Nodo izquierdo, derecho;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    Nodo raiz;

    void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    Nodo insertarRec(Nodo raiz, int valor) {
        if (raiz == null) return new Nodo(valor);
        if (valor < raiz.valor) raiz.izquierdo = insertarRec(raiz.izquierdo, valor);
        else if (valor > raiz.valor) raiz.derecho = insertarRec(raiz.derecho, valor);
        return raiz;
    }

    void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.derecho);
        }
    }

    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();
        int[] claves = {32,67,43,25,52,56,78,64,23,67};

        for (int c : claves) arbol.insertar(c);

        System.out.print("Recorrido In-Orden: ");
        arbol.inOrden(arbol.raiz);
    }
}

