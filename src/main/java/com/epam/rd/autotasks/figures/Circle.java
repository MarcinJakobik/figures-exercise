package com.epam.rd.autotasks.figures;

class Circle extends Figure {

    private final Point a;
    private final double r;

    public Circle(Point a, double r) {
        this.a = a;
        this.r = r;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(r,2);
    }

    @Override
    public String pointsToString() {
        return a.toString();
    }

    @Override
    public Point leftmostPoint() {
        return new Point(a.getX()-r,a.getY());
    }

    @Override
    public String toString(){
        return "Circle["+a.toString()+r+"]";
    }
}
