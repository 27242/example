package Variante;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your psy percentage: ");
        int psy = sc.nextInt();
        while (psy<=0||psy>=101){
            System.out.println("Invalid input - psy must be between 1 to 101");
            System.out.print("Enter your psy percentage: ");
            psy=sc.nextInt();}

        System.out.print("Enter your ability: ");
        String ability = sc.next();

        System.out.print("Enter your id: ");
        int id = sc.nextInt();

        System.out.print("Enter your name: ");
        String name = sc.nextLine();


        Nmembre Nmbr=new Nmembre(psy,ability,id,name);

        Nmbr.setPsy(psy);
        Nmbr.setAbility(ability);
        Nmbr.setId(id);
        Nmbr.setName(name);

        System.out.println("=============================================");
        System.out.println("Your Nmembre ID is: "+Nmbr.getId());
        System.out.println("Your Nmembre name is: "+Nmbr.getName());
        System.out.println("Your Nmembre psy percentage is: "+Nmbr.getPsy());
        System.out.println("Your Nmembre ability is: "+Nmbr.getAbility());
        System.out.println("=============================================");
    }
}
