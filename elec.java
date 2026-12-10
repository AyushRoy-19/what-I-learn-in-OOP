import java.util.*;

class elec {
    int ConsumerNo, prevmonth, currentmonth, amount;
    String ConsumerName, ConnectionType;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter consumer number: ");
        ConsumerNo = sc.nextInt();

        System.out.println("enter name of consumer");
        ConsumerName = sc.nextLine();

        System.out.println("enter reading of previous month");
        prevmonth = sc.nextInt();

        System.out.println("enter reading of this month");
        currentmonth = sc.nextInt();

        System.out.println("type of connection:(domestic or commercial)");
        ConnectionType = sc.nextLine();
    }

    double billCalculated() {
        int units = currentmonth - prevmonth;
        amount = 0;

        if (ConnectionType.equals("Domestic")) {
            if (units <= 100)
                return (units * 1);
            else if (units <= 200)
                return (100 + (units - 100) * 2.5);
            else if (units <= 500)
                return (100 + 100 * 2.5 + (units - 200) * 4);
            else
                return (100 + 100 * 2.5 + 300 * 4 + (units - 500) * 6);
        } else if (ConnectionType.equals("Commercial")) {
            if (units <= 100)
                return (units * 2);
            else if (units <= 200)
                return (100 * 2 + (units - 100) * 4.5);
            else if (units <= 500)
                return (100 * 2 + 100 * 4.5 + (units - 200) * 6);
            else
                return (100 * 2 + 100 * 4.5 + 300 * 6 + (units - 500) * 7);
        }
        return 0;
    }

    void display() {
        System.out.println(
                "Name \t Consumer No \t Previous Month Reading \t Current Month Reading \t Connection Type \t Amount");
        System.out.println(ConsumerName + "\t" + ConsumerNo + "\t" + prevmonth + "\t" + currentmonth + "\t"
                + ConnectionType + "\t" + amount);
    }

    public static void main(String args[]) {
        elec ob = new elec();
        ob.getData();
        ob.display();
    }

}