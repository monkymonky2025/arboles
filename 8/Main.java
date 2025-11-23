/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ocho;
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
    private Nodo insertarRec(Nodo actual, int clave) {
        if (actual == null) {
            return new Nodo(clave);
        }

        if (clave < actual.clave) {
            actual.izquierda = insertarRec(actual.izquierda, clave);
        } else if (clave > actual.clave) {
            actual.derecha = insertarRec(actual.derecha, clave);
        }

        return actual;
    }

    public void inorden() {
        System.out.print("Recorrido In-orden: ");
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(Nodo actual) {
        if (actual != null) {
            inordenRec(actual.izquierda);
            System.out.print(actual.clave + " ");
            inordenRec(actual.derecha);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        int[] B = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};

        int[] nuevasClaves = {24, 26, 27};

        ArbolBB arbol = new ArbolBB();

        for (int x : B) {
            arbol.insertar(x);
        }

        for (int x : nuevasClaves) {
            arbol.insertar(x);
        }
        arbol.inorden();
    }
}