package com.example.temperature_converter;

public class Main {
    Temperature temperature = new Temperature();
    public void run(){
        System.out.println("Fahrenheit: " + temperature.celsiusToFahrenHeit(53));
    }
    public static void main(String[] args) {
        new Main().run();
    }
}
