package com.example.biblioteca.dataEstructures;


import com.example.biblioteca.models.Libro;

public class SinglyLinkedList {

    Node head;

    //agregar un libro al final
    public void addBook(Libro libro){
        Node newNode = new Node(libro);//Crear un nuevo nodo
            if(head == null){// Verificacion de la lista vacia
                head =  newNode;
                return;
            }

            //Recorrido
            //(de la linea marcada en rojo me lo puedo aprender por que lo usaremos mucho)
            Node current = head;
                while (current.next != null) {// Recorrido de los nodos, hasta encontrar el ultimo
                    current = current.next;
                }

            //nnsercion
            current.next = newNode; //insertar un nuevo nodo al final de la list
    }


    // busca por id
    public Libro containsId(int id){
        Node current = head;
            while (current != null) {
                if (current.data.getId() == id) {//cuando comparamos primitivos si podemos hacer ==, pero cuando no se usa .equals
                    return current.data;
                }
                current = current.next;
            }
        return null;
    }


    //busca por titulo
     public Libro containsTitle(String titulo, String categoria) {
        Node current = head;
        while (current != null) {
            if (current.data.getTitulo().equalsIgnoreCase(titulo) && current.data.getCategoria().equalsIgnoreCase(categoria)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    

    // Listar todos los libros
    // public void imprimirCatalogo() {
    //     Node current = head;
    //     while (current != null) {
    //         System.out.println(current.data);
    //         current = current.next;
    //     }
    //     System.out.println("Null");
    // }

    // Obtener todos los libros como lista
    public Libro[] obtenerTodos() {
    int size = 0;
    Node current = head;
    while (current != null) {
        size++;
        current = current.next;
    }

    Libro[] libros = new Libro[size];
    current = head;
    int index = 0;
    while (current != null) {
        libros[index++] = current.data;
        current = current.next;
    }
    return libros;
}


    public boolean actualizarLibro(int id, String nuevoTitulo) {
    Node current = head;
    while (current != null) {
        if (current.data.getId() == id) {
            current.data.setTitulo(nuevoTitulo); // actualiza el título
            return true;
        }
        current = current.next;
    }
    return false; // si no se encontró
}


//     public void remove(int data){
//         if (head == null) { // pregunta si la lista esta vacia
//             return;
//         }
//         if (head.data == data) { //valida que el dato este en el head
//             head = head.next;
//             return;
//         }

//         Node current = head;
//             while (current.next != null && current.next.data != data) { //recorrer hasta encontrar el valor( valodando que el current.data sea diferente al valor que buscamos)
//                 current = current.next;   
//             }

//         current.next = current.next.next;
//     }


//     //imprimir una SingleLinkedList 
//     public void printList(){
//         Node current = head;
//             while (current != null) {
//                 System.out.println(current.data);
//                 current = current.next;
//             }

//             System.out.println("Null");
//     }




}