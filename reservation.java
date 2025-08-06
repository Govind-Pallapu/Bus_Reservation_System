package com.miniprojects;

import java.util.Scanner;

public class reservation implements Busreservation {
	private final int row = 5;
	private final int col = 5;
	private char[][] seats;

	public  reservation() {
		seats = new char[row][col];

		
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {
				seats[i][j] = 'A';
                System.out.print(seats[i][j]+" ");
			}
			System.out.println();
		}
	}

	@Override
	public void availiableseat() {
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {
				seats[i][j] = 'A';
				System.out.print(seats[i][j] + "  ");
			}
			System.out.println();
		}
	}

	@Override
	public void reservation() {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter row number: ");
		int row = sc.nextInt() - 1; // for 0-based indexing
		System.out.print("Enter column number: ");
		int col = sc.nextInt() - 1;

		if (row >= 0 && row < seats.length && col >= 0 && col < seats[0].length) {
			if (seats[row][col] == 'A') {
				seats[row][col] = '#';
				System.out.println("Seat reserved successfully!");
			} else {
				System.out.println("Seat is already reserved.");
			}

		} else {
			System.out.println("Invalid seat number.");
		}

	}

	@Override
	public void cancleation() {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter row number: ");
		int row = sc.nextInt() - 1; // for getting 0 base index
		System.out.print("Enter column number: ");
		int col = sc.nextInt() - 1;

		if (row >= 0 && row < seats.length && col >= 0 && col < seats[0].length) {
			if (seats[row][col] == '#') {
				seats[row][col] = 'A';
				System.out.println("Seat cancled successfully!");
			} else {
				System.out.println("Seat is already Aviliable.");
			}

		} else {
			System.out.println("Invalid  reserved seat number.");
		}
	}
	

	@Override
	public void displayseats() {
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {
				System.out.print(seats[i][j] + " ");
			}
			System.out.println();
		}
	}

}
