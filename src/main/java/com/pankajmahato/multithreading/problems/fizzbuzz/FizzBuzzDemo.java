package com.pankajmahato.multithreading.problems.fizzbuzz;

/*

Problem Statement
Implement the classic FizzBuzz problem using four threads:

Thread 1: Print "Fizz" for numbers divisible by 3
Thread 2: Print "Buzz" for numbers divisible by 5
Thread 3: Print "FizzBuzz" for numbers divisible by both
Thread 4: Print the number if none of the above apply

*/
public class FizzBuzzDemo {

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz(30);

        Thread fizz = new Thread(() -> {
            try {
                fizzBuzz.fizz();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Fizz");

        Thread buzz = new Thread(() -> {
            try {
                fizzBuzz.buzz();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Buzz");

        Thread fizzbuzz = new Thread(() -> {
            try {
                fizzBuzz.fizzbuzz();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "FizzBuzz");

        Thread number = new Thread(() -> {
            try {
                fizzBuzz.number();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Number");

        fizz.start();
        buzz.start();
        fizzbuzz.start();
        number.start();
    }
}
