/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
class Nodo {
    int clave;
    Nodo izquierda, derecha;

    public Nodo(int clave) {
        this.clave = clave;
        izquierda = derecha = null;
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

    public void buscar(int clave) {
        System.out.println("\nBuscando clave: " + clave);
        buscarRec(raiz, clave, "");
    }

    private void buscarRec(Nodo actual, int clave, String recorrido) {
        if (actual == null) {
            System.out.println("Recorrido: " + recorrido);
            System.out.println("Resultado: NO encontrado");
            return;
        }

        recorrido += actual.clave + " → ";
        if (clave == actual.clave) {
            System.out.println("Recorrido: " + recorrido);
            System.out.println("Resultado: ENCONTRADO");
            return;
        }
        if (clave < actual.clave) {
            buscarRec(actual.izquierda, clave, recorrido);
        } else {
            buscarRec(actual.derecha, clave, recorrido);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        int[] clavesB = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};

        ArbolBB arbol = new ArbolBB();

        for (int clave : clavesB) {
            arbol.insertar(clave);
        }

        arbol.buscar(23);
        arbol.buscar(24);
        arbol.buscar(25);
    }
}
