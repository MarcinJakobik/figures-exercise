package com.epam.rd.autotasks.figures;

class Triangle extends Figure{

    private final Point a;
    private final Point b;
    private final Point c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double x1 = a.getX(), y1 = a.getY();
        double x2 = b.getX(), y2 = b.getY();
        double x3 = c.getX(), y3 = c.getY();

        return Math.abs(
                x1*(y2 - y3) +
                        x2*(y3 - y1) +
                        x3*(y1 - y2)
        ) / 2.0;
    }

    @Override
    public String pointsToString() {
        return a.toString()+b.toString()+c.toString();
    }

    @Override
    public Point leftmostPoint(){
        Point leftmost = a;

        if (b.getX() < leftmost.getX()) {
            leftmost = b;
        }
        if (c.getX() < leftmost.getX()) {
            leftmost = c;
        }

        return leftmost;
    }


    public String toString() {
        return "Triangle["+a.toString()+b.toString()+c.toString()+"]";
    }
}
