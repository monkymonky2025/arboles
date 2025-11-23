

package com.mycompany.tres;

public class ArbolBST_C {
    class Nodo {
        String clave;
        Nodo izquierdo, derecho;

        Nodo(String clave) {
            this.clave = clave;
        }
    }

    Nodo raiz;

    void insertar(String clave) {
        raiz = insertarRec(raiz, clave);
    }
    Nodo insertarRec(Nodo raiz, String clave) {
        if (raiz == null) return new Nodo(clave);
        int cmp = clave.compareTo(raiz.clave);
        if (cmp < 0) raiz.izquierdo = insertarRec(raiz.izquierdo, clave);
        else if (cmp > 0) raiz.derecho = insertarRec(raiz.derecho, clave);
        return raiz;
    }
    void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.print(nodo.clave + " ");
            inOrden(nodo.derecho);
        }
    }
    public static void main(String[] args) {
        ArbolBST_C arbol = new ArbolBST_C();
        String[] claves = {"A","Y","E","F","G","X","W","U","Z","R","B"};
        for (String c : claves) arbol.insertar(c);
        System.out.print("Recorrido In-Orden: ");
        arbol.inOrden(arbol.raiz);
    }
}