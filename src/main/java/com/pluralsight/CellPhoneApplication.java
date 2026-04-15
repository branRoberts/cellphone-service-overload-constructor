package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone cellPhone1 = new CellPhone();

        System.out.print("What is the serial number? ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.print("What model is the phone? ");
        String model = scanner.nextLine();
        System.out.print("What is the carrier? ");
        String carrier = scanner.nextLine();
        System.out.print("What is the phone number? ");
        String phoneNumber = scanner.nextLine();
        System.out.print("What is the owner? ");
        String owner = scanner.nextLine();


        cellPhone1.setSerialNumber(serialNumber);
        cellPhone1.setModel(model);
        cellPhone1.setCarrier(carrier);
        cellPhone1.setPhoneNumber(phoneNumber);
        cellPhone1.setOwner(owner);

        display(cellPhone1);


        CellPhone cellPhone2 = new CellPhone();

        System.out.print("What is the serial number? ");
        serialNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.print("What model is the phone? ");
        model = scanner.nextLine();
        System.out.print("What is the carrier? ");
        carrier = scanner.nextLine();
        System.out.print("What is the phone number? ");
        phoneNumber = scanner.nextLine();
        System.out.print("What is the owner? ");
        owner = scanner.nextLine();


        cellPhone2.setSerialNumber(serialNumber);
        cellPhone2.setModel(model);
        cellPhone2.setCarrier(carrier);
        cellPhone2.setPhoneNumber(phoneNumber);
        cellPhone2.setOwner(owner);

        display(cellPhone2);



        CellPhone cellPhone3 = new CellPhone(34980,"Motto","Verizon","973-908-2838","bill");


        display(cellPhone3);

        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone1.getPhoneNumber());
        cellPhone3.dial(cellPhone1.getPhoneNumber());


        // optional step

        cellPhone1.dial(cellPhone3);


    }
    public static void display(CellPhone phone){
        System.out.println("Serial Number: " +  phone.getSerialNumber());
        System.out.println("Model: " +  phone.getModel());
        System.out.println("Carrier: " +  phone.getCarrier());
        System.out.println("Phone Number: " +  phone.getPhoneNumber());
        System.out.println("Owner: " +  phone.getOwner());
    }

}
