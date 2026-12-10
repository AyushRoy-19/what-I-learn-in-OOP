class square {
    int side;

    square(int l) {
        side = l;
    }

    void Sqarea() {
        System.out.println("The area of the square is: " + side * side);
    }
}

class rectangle extends square {
    int breadth;

    rectangle(int l, int b) {
        super(l);
        breadth = b;
    }

    void Rectarea() {
        System.out.println("The area of the rectangle is: " + side * breadth);
    }
}

class circle extends rectangle {
    int radius;

    circle(int l, int r, int b) {
        super(l, b);
        radius = r;
    }

    void Cirarea() {
        System.out.println("The area of the circle is: " + 3.14 * radius * radius);
    }
}

class inheritance {
    public static void main(String args[]) {
        circle ob = new circle(5, 6, 7);
        ob.Sqarea();
        ob.Rectarea();
        ob.Cirarea();
    }
}
