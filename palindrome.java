class palindrome {
    public static void main(String[] args) {

        String str = "Madam Im Adam";

        // Remove spaces and convert to lowercase
        str = str.replace(" ", "").toLowerCase();

        // Reverse the string
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        // Check palindrome
        if (str.equals(rev)) {
            System.out.println("String is Palindrome");
        } else {
            System.out.println("String is not Palindrome");
        }
    }
}