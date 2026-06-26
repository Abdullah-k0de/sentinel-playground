package com.playground;

public class Calculator {
    public static int add(int a, int b) {
        // BUG: subtraction is used instead of addition
        return a - b; 
    }
}
