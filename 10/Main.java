/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dies;

class Nodo {
    int clave;
    Nodo izquierda, derecha;

    public Nodo(int clave) {
        this.clave = clave;
    }
}
class ArbolBB {
    Nodo raiz;
    public void insertar(int clave) {
        raiz = insertarRec(raiz, clave);
    }
    private Nodo insertarRec(Nodo nodo, int clave) {
        if (nodo == null) return new Nodo(clave);

        if (clave < nodo.clave) nodo.izquierda = insertarRec(nodo.izquierda, clave);
        else if (clave > nodo.clave) nodo.derecha = insertarRec(nodo.derecha, clave);

        return nodo;
    }

    public void eliminar(int clave) {
        raiz = eliminarRec(raiz, clave);
    }

    private Nodo eliminarRec(Nodo nodo, int clave) {
        if (nodo == null) return null;

        if (clave < nodo.clave) {
            nodo.izquierda = eliminarRec(nodo.izquierda, clave);
        } else if (clave > nodo.clave) {
            nodo.derecha = eliminarRec(nodo.derecha, clave);
        } else {
            if (nodo.izquierda == null && nodo.derecha == null) {
                return null;
            }
            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha == null) return nodo.izquierda;

            Nodo sucesor = minValor(nodo.derecha);
            nodo.clave = sucesor.clave;
            nodo.derecha = eliminarRec(nodo.derecha, sucesor.clave);
        }

        return nodo;
    }

    private Nodo minValor(Nodo nodo) {
        while (nodo.izquierda != null) {
            nodo = nodo.izquierda;
        }
        return nodo;
    }

    public void inorden() {
        System.out.print("In-orden: ");
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(Nodo nodo) {
        if (nodo != null) {
            inordenRec(nodo.izquierda);
            System.out.print(nodo.clave + " ");
            inordenRec(nodo.derecha);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        int[] A = {10, 43, 24, -10, 54, 0, 23, 82};
        int[] eliminar = {10, 54, 82};

        ArbolBB arbol = new ArbolBB();

        for (int v : A) arbol.insertar(v);

        for (int v : eliminar) arbol.eliminar(v);
        arbol.inorden();
    }
}