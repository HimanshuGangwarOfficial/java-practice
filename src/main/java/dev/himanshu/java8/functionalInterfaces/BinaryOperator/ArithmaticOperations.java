package dev.himanshu.java8.functionalInterfaces.ArithmaticOperations;

import java.util.function.BinaryOperator;

public class BinaryOperatorDemo {

    public static void main(String[] args) {

    }

    public static int operate(int m, int n){
        BinaryOperator<Integer> additionOperator = Integer::sum;
        BinaryOperator<Integer> multiplyOperator = (a,b)->a*b;
        BinaryOperator<Integer> divideOperator = (a,b)->a/b;
        BinaryOperator<Integer> subtractOperator = (a,b)->a-b;

        return performOperation(m,n,additionOperator);
    }

    private static int performOperation(int m, int n, BinaryOperator<Integer> binaryOperator){

        return 0;
    }
}
