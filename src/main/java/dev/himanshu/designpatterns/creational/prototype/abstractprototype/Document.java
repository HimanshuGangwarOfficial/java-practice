package dev.himanshu.designpatterns.creational.prototype.abstractprototype;

public interface Document extends Cloneable{

    Document clone();
    void print();
}
