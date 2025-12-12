package com.example.biblioteca.dataEstructures;

import com.example.biblioteca.models.Usuario;

public class UsuarioNode {

    Usuario data; // este apunta al contenido del,nodo que e sun libro 
    UsuarioNode next; // este apunta a la referencia del nodo sguinete por decir la envoltura no como tal  al dato del nodo

    public UsuarioNode(Usuario data){
        this.data = data;
        this.next = null; //esto se puede omitir o dejar para recordar que se inicializa como null
    }

}
