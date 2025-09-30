package com.acme.basic;

public class HelloWorld {

  void sayHello() {
    System.out.println("Hello World!");
  }

  int add(int a, int b) {
    System.out.println("The sum is: " + (a + b));
    return a + b;
  }

  void notCovered() {
    System.out.println("This method is not covered by unit tests");
  }

}
