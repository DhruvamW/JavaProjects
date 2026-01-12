/*Write a Java program to manage stock information for multiple products. The program
should store the product name, product price, and quantity in separate one
dimensional arrays for n items. The user should be able to specify which products they
want to purchase and the desired quantity for each. Based on the user’s input, the
program should generate and display the total bill. */

import java.util.Scanner;
public class Bill_Generator {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n= sc.nextInt();


        String prodNames[]= new String[n];
        float prodDeet[][]= new float[n][2];

        for (int i=0; i<n; i++){
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            prodNames[i]= sc.nextLine();

            System.out.print("Enter Product Price: ");
            prodDeet[i][0]= sc.nextFloat();
            sc.nextLine();

            System.out.print("Do you want to buy the product? (yes/no): ");
            String resp= sc.nextLine();
            resp= resp.toLowerCase();

            if(resp.equals("yes")){
                System.out.print("Enter Quantity of Product bought: ");
                prodDeet[i][1]= sc.nextFloat();
            }
            else {
                System.out.println("Product NOT Bought!!");
                prodDeet[i][1]= 0;
            }
        }
        System.out.println("***BILL***");
        float totalBillAmount=0;
        for (int i=0; i<n; i++){
            System.out.printf("Product Name: %s\n", prodNames[i]);
            float totalAmount = prodDeet[i][1] * prodDeet[i][0];
            totalBillAmount += totalAmount;
            System.out.println("Product Price: "+prodDeet[i][0]);
            System.out.println("Product Quantity Bought: "+prodDeet[i][1]);
            System.out.println("Total Price: "+ totalAmount);
            System.out.println();
        }
        System.out.println("Total Bill Amount: "+ totalBillAmount);

        sc.close();
    }
}
