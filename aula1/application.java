package aula1;

import java.util.Scanner;

import entities.Rent;


public class application {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int [] vectRoom = new int[10];
        System.out.print("How many rooms will be rented? ");
        int n = sc.nextInt();
        Rent [] vect = new Rent[n];
        
       
        for(int i=0; i< vect.length; i++) {
            int x = i;
            x += 1;
            System.out.println("Rent #:" + x);
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Room: ");
            int room = sc.nextInt();
             
            vect[i] = new Rent(name, email, room);

        }

        System.out.println();
        System.out.println("Busy rooms:");
        for(int i = 0; i < vect.length; i++) {
            if(vect[i] != null) {
                System.out.println(vect[i]);
            }
            
        }
        
        
        sc.close();

    }

   
}
