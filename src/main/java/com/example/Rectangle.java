/*
* File: Rectangle.java
* Author: Magyar Márk
* Copyright: 2026, Magyar Márk
* Group: Szoft I/N
* Date: 2026-04-28
* Github: https://github.com/DexTher22/atlos_dolgozat
* Licenc: MIT
*/

package com.example;

public class Rectangle {
    public static double calcDiagonal(double sideA, double sideB) {
        return Math.sqrt(Math.pow(sideA, 2) + Math.pow(sideB, 2));
    }
}
