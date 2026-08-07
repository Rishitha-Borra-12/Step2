import java.util.Scanner;

public class VIP {

    static String validateCustomerId(String customerId) {

        if (customerId.startsWith("VIP-"))
            return "VIP Customer";

        return "Regular Customer";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();

        System.out.println(validateCustomerId(id));

        sc.close();
    }
}
    

