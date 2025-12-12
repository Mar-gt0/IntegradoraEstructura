package com.example.biblioteca.dataEstructures;


import com.example.biblioteca.models.Prestamo;

public class PrestamoSinglyLindekList {

PrestamoNode head;

    //agregar un libro al final
    public void addPrestamo(Prestamo prestamo){
        PrestamoNode newNode = new PrestamoNode(prestamo);//Crear un nuevo nodo
            if(head == null){// Verificacion de la lista vacia
                head =  newNode;
                return;
            }

            //Recorrido
            //(de la linea marcada en rojo me lo puedo aprender por que lo usaremos mucho)
            PrestamoNode current = head;
                while (current.next != null) {// Recorrido de los nodos, hasta encontrar el ultimo
                    current = current.next;
                }

            //nnsercion
            current.next = newNode; //insertar un nuevo nodo al final de la list
    }


    // busca por id
    public Prestamo containsId(int id){
        PrestamoNode current = head;
            while (current != null) {
                if (current.data.getId() == id) {//cuando comparamos primitivos si podemos hacer ==, pero cuando no se usa .equals
                    return current.data;
                }
                current = current.next;
            }
        return null;
    }

    public int size() {
    int count = 0;
    PrestamoNode current = head;
    while (current != null) {
        count++;
        current = current.next;
    }
    return count;
}

    public void recorrido() {
        PrestamoNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public Prestamo get(int index) {
    PrestamoNode current = head; // empezar desde el primer nodo
    int contador = 0;

    while (current != null) {
        if (contador == index) {
            return current.data; // devolvemos el prestamo en la posición i
        }
        current = current.next;
        contador++;
    }
    return null; // si el índice es inválido
}
    

}
