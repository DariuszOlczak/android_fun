package com.example.practice1;

public interface ListInterface<T> {

    void addToList(T item);
    int findIndex(T item);
    void removeFromList(T item);
    void listItems();

}
