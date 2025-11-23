/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.nueve;

class Nodo {

    String clave;
    Nodo izquierda, derecha;

    public Nodo(String clave) {
        this.clave = clave;
    }
}

class ArbolBB {

    Nodo raiz;

    public void insertar(String clave) {
        raiz = insertarRec(raiz, clave);
    }

    private Nodo insertarRec(Nodo actual, String clave) {
        if (actual == null) {
            return new Nodo(clave);
        }

        if (clave.compareTo(actual.clave) < 0) {
            actual.izquierda = insertarRec(actual.izquierda, clave);
        } else if (clave.compareTo(actual.clave) > 0) {
            actual.derecha = insertarRec(actual.derecha, clave);
        }

        return actual;
    }

    public void inorden() {
        System.out.print("In-orden: ");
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

        String[] C = {"A", "Y", "E", "F", "G", "X", "W", "U", "Z", "R", "B"};

        String[] nuevasClaves = {"L", "M", "N", "O"};

        ArbolBB arbol = new ArbolBB();
        for (String s : C) {
            arbol.insertar(s);
        }
        for (String s : nuevasClaves) {
            arbol.insertar(s);
        }
        arbol.inorden();
    }
}
