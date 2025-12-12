package com.example.biblioteca.dataEstructures;


import com.example.biblioteca.models.Prestamo;

public class PrestamoNode {
    Prestamo data; // este apunta al contenido del,nodo que e sun libro 
    PrestamoNode next; // este apunta a la referencia del nodo sguinete por decir la envoltura no como tal  al dato del nodo

    public PrestamoNode(Prestamo prestamo){
        this.data = prestamo;
        this.next = null; //esto se puede omitir o dejar para recordar que se inicializa como null
    }
}
