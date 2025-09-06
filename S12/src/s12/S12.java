/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package s12;

/**
 * S12 - Convert binary, octal and hexadecimal to decimal.
 *
 * @author QUYENTTTCE200993
 */
public class S12 {

    /**
     * Provides a menu for users to convert numbers from binary, octal, and
     * hexadecimal to decimal.
     *
     * @param args program starting point.
     */
    public static void main(String[] args) {
        Convert convert = new Convert();
        int choice;

        do {

            // Display menu
            System.out.println("--- Converter Menu ---");
            System.out.println("1. Convert binary number to decimal number");
            System.out.println("2. Convert octal number to decimal number");
            System.out.println("3. Convert hexadecimal number to decimal number");
            System.out.println("4. Exit");

            choice = convert.readMenuChoice();

            switch (choice) {
                case 1:
                    int binaryResult = convert.binaryToDecimal();
                    System.out.println("Decimal result: " + binaryResult);
                    break;
                case 2:
                    int octalResult = convert.octalToDecimal();
                    System.out.println("Decimal result: " + octalResult);
                    break;
                case 3:
                    int hexResult = convert.hexadecimalToDecimal();
                    System.out.println("Decimal result: " + hexResult);
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;
            }
        } while (choice != 4);
    }
}
// 1C3 = 3x16^0 + 12x16^1 + 1x16^2 =451