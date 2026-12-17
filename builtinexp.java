class builtinexp {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            int c = a / b;
            System.out.println(c);
        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }

        try {
            int arr[] = { 10, 20, 30 };

            System.out.println(arr[5]);
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        }
    }
}