package com.example.biblioteca.dataEstructures;

public interface IQueue<T> {
    void offer(T element);
    T poll();
    //T peek();
   // void print();
    boolean isEmpty();
     int Size();
}