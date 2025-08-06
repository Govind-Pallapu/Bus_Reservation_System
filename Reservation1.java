package com.miniprojects;

import java.util.Scanner;

public class Reservation1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		Busreservation b=new reservation();
		
       
		System.out.println("Welcome to Vcube Bus reservation");
		while(true) {
		System.out.println("Availiable opetions :");
		System.out.println("1-->availaiable seats");
		System.out.println("2-->Reserve seats");
		System.out.println("3-->cancle seats");
		System.out.println("4--> display seats");

		System.out.println("choose option");
		int option=sc.nextInt();
		
		switch(option) {
		case 1->b.availiableseat();
		case 2->b.reservation();
		case 3->b.cancleation();
		case 4->b.displayseats();
		default ->System.out.println("invalid option");
		}
		
	}

}
}
