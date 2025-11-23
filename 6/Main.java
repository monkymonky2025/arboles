/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seis;

class Nodo {
    char clave;
    Nodo izquierda, derecha;

    public Nodo(char clave) {
        this.clave = clave;
        izquierda = derecha = null;
    }
}
class ArbolBB {
    Nodo raiz;
    public void insertar(char clave) {
        raiz = insertarRec(raiz, clave);
    }
    private Nodo insertarRec(Nodo actual, char clave) {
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

    public void buscar(char clave) {
        System.out.println("\nBuscando clave: " + clave);
        buscarRec(raiz, clave, "");
    }

    private void buscarRec(Nodo actual, char clave, String recorrido) {
        if (actual == null) {
            System.out.println("Recorrido: " + recorrido);
            System.out.println("Resultado: NO encontrado");
            return;
        }

        recorrido += actual.clave + " -> ";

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

        char[] clavesC = {'A','Y','E','F','G','X','W','U','Z','R','B'};

        ArbolBB arbol = new ArbolBB();

        for (char c : clavesC) {
            arbol.insertar(c);
        }
        arbol.buscar('U');
        arbol.buscar('V');
        arbol.buscar('W');
    }
}