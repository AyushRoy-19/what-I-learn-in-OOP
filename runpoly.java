public class runpoly {
    void fun(int a) {
        System.out.println("The value of a is: " + a);
    }
}

class runpoly1 extends runpoly {
    void fun(int a) {
        System.out.println("The value of a is: " + a * a);
    }
}

class runpoly2 extends runpoly1 {
    public static void main(String args[]) {
        runpoly2 ob = new runpoly2();
        ob.fun(5);
    }

}