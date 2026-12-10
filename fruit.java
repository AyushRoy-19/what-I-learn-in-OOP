class fruit {
    String name, taste, size;

    fruit(String n, String t, String s) {
        name = n;
        taste = t;
        size = s;
    }

    void eat() {
        System.out.println("The fruit is " + name + " and it is " + taste + " in taste and it is " + size + " in size");
    }
}

class apple extends fruit {
    apple(String n, String t, String s) {
        super(n, t, s);
    }

    void eat() {
        System.out.println("The fruit is " + name + " and it is " + taste + " in taste and it is " + size + " in size");
    }
}

class orange extends fruit {
    orange(String n, String t, String s) {
        super(n, t, s);
    }

    void eat() {
        System.out.println("The fruit is " + name + " and it is " + taste + " in taste and it is " + size + " in size");
    }
}

class fruitmain {
    public static void main(String args[]) {
        apple a = new apple("Apple", "Sweet", "Medium");
        orange o = new orange("Orange", "Sour", "Small");
        a.eat();
        o.eat();
    }
}
