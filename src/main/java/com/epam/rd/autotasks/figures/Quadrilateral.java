package com.epam.rd.autotasks.figures;

class Quadrilateral extends Figure {

    private final Point a;
    private final Point b;
    private final Point c;
    private final Point d;

    public Quadrilateral(Point a, Point b, Point c, Point d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    @Override
    public double area() {
        Triangle one = new Triangle(a, b, c);
        Triangle two = new Triangle(a, c, d);
        return one.area()+ two.area();
    }

    @Override
    public String pointsToString() {
        return a.toString()+b.toString()+c.toString()+d.toString();
    }

    @Override
    public Point leftmostPoint() {
            Point leftmost = a;

            if (b.getX() < leftmost.getX()) {
                leftmost = b;
            }
            if (c.getX() < leftmost.getX()) {
                leftmost = c;
            }
            if (d.getX() < leftmost.getX()) {
                leftmost = d;
            }

            return leftmost;
        }

    public String toString() {
        return "Quadrilateral["+a.toString()+b.toString()+c.toString()+d.toString()+"]";
    }
}
