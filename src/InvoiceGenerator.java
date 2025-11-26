import java.util.Scanner;

public class InvoiceGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Bill To Information
        System.out.println("=== BILL TO INFORMATION ===");
        System.out.print("Company Name: ");
        String billCompany = scanner.nextLine();
        System.out.print("Address Line 1: ");
        String billAddress1 = scanner.nextLine();
        System.out.print("Address Line 2: ");
        String billAddress2 = scanner.nextLine();
        System.out.print("GSTIN: ");
        String billGSTIN = scanner.nextLine();
        System.out.print("Contact: ");
        String billContact = scanner.nextLine();
        System.out.print("Email: ");
        String billEmail = scanner.nextLine();

        // Ship To Information
        System.out.println("\n=== SHIP TO INFORMATION ===");
        System.out.print("Company Name: ");
        String shipCompany = scanner.nextLine();
        System.out.print("Address Line 1: ");
        String shipAddress1 = scanner.nextLine();
        System.out.print("Address Line 2: ");
        String shipAddress2 = scanner.nextLine();
        System.out.print("GSTIN: ");
        String shipGSTIN = scanner.nextLine();
        System.out.print("Contact: ");
        String shipContact = scanner.nextLine();
        System.out.print("Email: ");
        String shipEmail = scanner.nextLine();

        // Payment Information
        System.out.println("\n=== PAYMENT INFORMATION ===");
        System.out.print("Payment Date: ");
        String paymentDate = scanner.nextLine();
        System.out.print("Payment Terms: ");
        String paymentTerms = scanner.nextLine();

        // Product 1
        System.out.println("\n=== PRODUCT 1 ===");
        System.out.print("Product Code: ");
        String code1 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name1 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn1 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty1 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units1 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate1 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax1 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 2
        System.out.println("\n=== PRODUCT 2 ===");
        System.out.print("Product Code: ");
        String code2 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name2 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn2 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty2 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units2 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate2 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax2 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 3
        System.out.println("\n=== PRODUCT 3 ===");
        System.out.print("Product Code: ");
        String code3 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name3 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn3 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty3 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units3 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate3 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax3 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 4
        System.out.println("\n=== PRODUCT 4 ===");
        System.out.print("Product Code: ");
        String code4 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name4 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn4 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty4 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units4 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate4 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax4 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 5
        System.out.println("\n=== PRODUCT 5 ===");
        System.out.print("Product Code: ");
        String code5 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name5 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn5 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty5 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units5 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate5 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax5 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 6
        System.out.println("\n=== PRODUCT 6 ===");
        System.out.print("Product Code: ");
        String code6 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name6 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn6 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty6 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units6 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate6 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax6 = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        // Product 7
        System.out.println("\n=== PRODUCT 7 ===");
        System.out.print("Product Code: ");
        String code7 = scanner.nextLine();
        System.out.print("Product Name: ");
        String name7 = scanner.nextLine();
        System.out.print("HSN Code: ");
        String hsn7 = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty7 = scanner.nextInt();
        System.out.print("Units: ");
        scanner.nextLine(); // consume newline
        String units7 = scanner.nextLine();
        System.out.print("Rate: ");
        double rate7 = scanner.nextDouble();
        System.out.print("Tax (%): ");
        double tax7 = scanner.nextDouble();

        scanner.close();

        // Calculations
        double subtotal1 = qty1 * rate1;
        double taxAmount1 = subtotal1 * (tax1 / 100);
        double amount1 = subtotal1 + taxAmount1;

        double subtotal2 = qty2 * rate2;
        double taxAmount2 = subtotal2 * (tax2 / 100);
        double amount2 = subtotal2 + taxAmount2;

        double subtotal3 = qty3 * rate3;
        double taxAmount3 = subtotal3 * (tax3 / 100);
        double amount3 = subtotal3 + taxAmount3;

        double subtotal4 = qty4 * rate4;
        double taxAmount4 = subtotal4 * (tax4 / 100);
        double amount4 = subtotal4 + taxAmount4;

        double subtotal5 = qty5 * rate5;
        double taxAmount5 = subtotal5 * (tax5 / 100);
        double amount5 = subtotal5 + taxAmount5;

        double subtotal6 = qty6 * rate6;
        double taxAmount6 = subtotal6 * (tax6 / 100);
        double amount6 = subtotal6 + taxAmount6;

        double subtotal7 = qty7 * rate7;
        double taxAmount7 = subtotal7 * (tax7 / 100);
        double amount7 = subtotal7 + taxAmount7;

        double total = amount1 + amount2 + amount3 + amount4 + amount5 + amount6 + amount7;
        double discountRate = 0.6368;
        double discounts = total * (discountRate / 100);
        double grandTotal = total - discounts;

        // Generate Invoice
        System.out.println("\n\n");
        System.out.println("================================================================================");
        System.out.println("                              SALES INVOICE                                     ");
        System.out.println("================================================================================");
        System.out.println();
        System.out.println("Bill To:                                    Ship To:");
        System.out.println();
        System.out.println(billCompany + "                              " + shipCompany);
        System.out.println(billAddress1 + "                         " + shipAddress1);
        System.out.println(billAddress2 + "              " + shipAddress2);
        System.out.println("GSTIN:" + billGSTIN + "                          GSTIN:" + shipGSTIN);
        System.out.println("Contact: " + billContact + "                    Contact: " + shipContact);
        System.out.println("Email: " + billEmail + "           Email: " + shipEmail);
        System.out.println();
        System.out.println("Payment Date: " + paymentDate + "                 Payment Terms: " + paymentTerms);
        System.out.println();
        System.out.println("================================================================================");
        System.out.printf("%-6s %-13s %-22s %-12s %-10s %-8s %-8s %-6s %-10s%n",
                "S.No", "Product Code", "Product Name", "HSN code", "Quantity", "Units", "Rate", "Tax", "Amount");
        System.out.println("================================================================================");

        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                1, code1, name1, hsn1, qty1, units1, rate1, tax1, amount1);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                2, code2, name2, hsn2, qty2, units2, rate2, tax2, amount2);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                3, code3, name3, hsn3, qty3, units3, rate3, tax3, amount3);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                4, code4, name4, hsn4, qty4, units4, rate4, tax4, amount4);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                5, code5, name5, hsn5, qty5, units5, rate5, tax5, amount5);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                6, code6, name6, hsn6, qty6, units6, rate6, tax6, amount6);
        System.out.printf("%-6d %-13s %-22s %-12s %-10d %-8s %-8.2f %-6.0f%% %-10.2f%n",
                7, code7, name7, hsn7, qty7, units7, rate7, tax7, amount7);

        System.out.println("================================================================================");
        System.out.printf("%73s %10.2f%n", "Total", total);
        System.out.println();
        System.out.printf("%73s %10.2f%n", "Discounts", discounts);
        System.out.println();
        System.out.printf("%73s %10.2f%n", "Grand total", grandTotal);
        System.out.println("================================================================================");
    }
}