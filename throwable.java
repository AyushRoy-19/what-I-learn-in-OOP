class throwable {
    public static void main(String[] args) {

        try {
            Throwable t = new Throwable("Something went wrong");

            throw t;
        }

        catch (Throwable e) {
            System.out.println("Exception caught");
            System.out.println(e.getMessage());
        }
    }
}