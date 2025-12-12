package com.example.biblioteca.dataEstructures;

import com.example.biblioteca.models.Usuario;

public class UsuarioSinglyLinkedList {
     UsuarioNode head;

    //agregar un libro al final
    public void addUser(Usuario usuario){
        UsuarioNode newNode = new UsuarioNode(usuario);//Crear un nuevo nodo
            if(head == null){// Verificacion de la lista vacia
                head =  newNode;
                return;
            }

            //Recorrido
            //(de la linea marcada en rojo me lo puedo aprender por que lo usaremos mucho)
            UsuarioNode current = head;
                while (current.next != null) {// Recorrido de los nodos, hasta encontrar el ultimo
                    current = current.next;
                }
            //Insercion
            current.next = newNode; //Insertar un nuevo nodo al final de la list
    }

    // busca por id
    public Usuario containsId(int id){
        UsuarioNode current = head;
            while (current != null) {
                if (current.data.getId() == id) {//cuando comparamos primitivos si podemos hacer ==, pero cuando no se usa .equals
                    return current.data;
                }
                current = current.next;
            }
        return null;
    }

     public Usuario[] obtenerTodos() {
    int size = 0;
    UsuarioNode current = head;
    while (current != null) {
        size++;
        current = current.next;
    }

    Usuario[] usuarios = new Usuario[size];
    current = head;
    int index = 0;
    while (current != null) {
        usuarios[index++] = current.data;
        current = current.next;
    }
    return usuarios;
}

    
}

