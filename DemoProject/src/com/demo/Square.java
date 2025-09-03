package com.demo;

public class Square implements Drawable, Fillable {
    public void drawingColor() {
        System.out.println("Square drawing color: Red");
    }

    public void thickness() {
        System.out.println("Square thickness: 4px");
    }

    public void fillingColor() {
        System.out.println("Square filling color: Pink");
    }

    public void size() {
        System.out.println("Square size: Side 15 units");
    }
}