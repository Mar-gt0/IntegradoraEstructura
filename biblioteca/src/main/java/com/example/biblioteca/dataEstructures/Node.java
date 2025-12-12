package com.example.biblioteca.dataEstructures;

import com.example.biblioteca.models.Libro;

public class Node {
    Libro data; // este apunta al contenido del,nodo que e sun libro 
    Node next; // este apunta a la referencia del nodo sguinete por decir la envoltura no como tal  al dato del nodo

    public Node(Libro libro){
        this.data = libro;
        this.next = null; //esto se puede omitir o dejar para recordar que se inicializa como null
    }

}
