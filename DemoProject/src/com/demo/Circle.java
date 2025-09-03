package com.demo;

public class Circle implements Drawable, Fillable {
    public void drawingColor() {
        System.out.println("Circle drawing color: Blue");
    }

    public void thickness() {
        System.out.println("Circle thickness: 3px");
    }

    public void fillingColor() {
        System.out.println("Circle filling color: Light Blue");
    }

    public void size() {
        System.out.println("Circle size: Radius 10 units");
    }
}