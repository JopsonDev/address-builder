import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        StringBuilder address = new StringBuilder();
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Please provide the following information");
        System.out.print("Full name: ");
        String fullName = myScanner.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = myScanner.nextLine();
        System.out.print("Billing City: ");
        String billingCity = myScanner.nextLine();
        System.out.print("Billing State: ");
        String billingState = myScanner.nextLine().toUpperCase();
        System.out.print("Billing Zip: ");
        String billingZip = myScanner.nextLine();

        System.out.print("Shipping Street: ");
        String shippingStreet = myScanner.nextLine();
        System.out.print("Shipping City: ");
        String shippingCity = myScanner.nextLine();
        System.out.print("Shipping State: ");
        String shippingState = myScanner.nextLine().toUpperCase();
        System.out.print("Shipping Zip: ");
        String shippingZip = myScanner.nextLine();

        address.append("\n");
        address.append(fullName).append("\n\n");
        address.append("Billing Adress:").append("\n");
        address.append(billingStreet).append("\n");
        address.append(billingCity).append(", ");
        address.append(billingState).append(" ");
        address.append(billingZip).append("\n\n");
        address.append("Shipping Address:").append("\n");
        address.append(shippingStreet).append("\n");
        address.append(shippingCity).append(", ");
        address.append(shippingState).append(" ");
        address.append(shippingZip);

        String addressString = address.toString();
        System.out.println(addressString);

    }
}
