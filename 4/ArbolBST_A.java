/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cuatro;

public class ArbolBST_A {
    class Nodo {
        int clave;
        Nodo izquierdo, derecho;

        Nodo(int clave) {
            this.clave = clave;
        }
    }
    Nodo raiz;
    void insertar(int clave) {
        raiz = insertarRec(raiz, clave);
    }
    Nodo insertarRec(Nodo raiz, int clave) {
        if (raiz == null) return new Nodo(clave);

        if (clave < raiz.clave) raiz.izquierdo = insertarRec(raiz.izquierdo, clave);
        else if (clave > raiz.clave) raiz.derecho = insertarRec(raiz.derecho, clave);

        return raiz;
    }
    boolean buscar(int clave) {
        Nodo actual = raiz;

        System.out.print("Buscando " + clave + " Recorrido: ");

        while (actual != null) {
            System.out.print(actual.clave + " -> ");

            if (clave == actual.clave) {
                System.out.println(" FIN ");
                return true;
            } else if (clave < actual.clave) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }
        System.out.println("FIN");
        return false;
    }

    public static void main(String[] args) {

        ArbolBST_A arbol = new ArbolBST_A();

        int[] clavesA = {10, 43, 24, -10, 54, 0, 23, 82, 43};

        for (int c : clavesA) arbol.insertar(c);

        int[] busquedas = {22, 0, 24, 23};

        for (int valor : busquedas) {
            boolean encontrado = arbol.buscar(valor);
            if (encontrado)
                System.out.println("️ La clave " + valor + " SÍ está en el árbol\n");
            else
                System.out.println(" La clave " + valor + " NO está en el árbol\n");
        }
    }
}