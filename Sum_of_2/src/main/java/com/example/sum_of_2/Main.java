package com.example.sum_of_2;

public class Main {
    MathOperations myMaths = new MathOperations();
    public void run(){
        System.out.println(myMaths.add(13, 17));
    }
    public static void main(String[] args) {
        new Main().run();
    }
}
