
//Don & Andrew
//June 2023
//SudokuSolver
//User enters Sudoku board and program will solve it

import java.util.Scanner; //imports the Scanner class to get user input

public class DonsAndAndrewsSudokuSolver {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); // creates a Scanner object

		// object declarations
		int[][] grid = new int[9][9];
		boolean start = true;
		String loop;
		final String RESET = "\u001B[0m";
		final String RED = "\u001B[31m";

		// introduction and how to use program
		System.out.println(
				"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
		System.out.println("───▄▀▀▀▄▄▄▄▄▄▄▀▀▀▄───\n" + "───█▒▒░░░░░░░░░▒▒█───\n" + "────█░░█░░░░░█░░█────\n"
				+ "─▄▄──█░░░▀█▀░░░█──▄▄─\n" + "█░░█─▀▄░░░░░░░▄▀─█░░█\n" + "█▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀█\n"
				+ "█░░╦─╦╔╗╦─╔╗╔╗╔╦╗╔╗░░█\n" + "█░░║║║╠─║─║─║║║║║╠─░░█\n" + "█░░╚╩╝╚╝╚╝╚╝╚╝╩─╩╚╝░░█\n");
		System.out.println("Welcome to Don and Andrew's Sudoku solver!\n");
		System.out.println("Input a 9x9 Sudoku board and our program will solve it!\n");
		System.out.println("Or the program will tell you if there is no solution.\n");
		System.out.println(
				"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
		System.out.println("Press any key to begin. ");
		sc.nextLine();
		System.out.println(
				"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

		while (start) {

			// displays the blank grid
			System.out.println("     1   2   3   4   5   6   7   8   9\n" + "   ╔═══╤═══╤═══╦═══╤═══╤═══╦═══╤═══╤═══╗\n"
					+ "1  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "2  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "3  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╠═══╪═══╪═══╬═══╪═══╪═══╬═══╪═══╪═══╣\n"
					+ "4  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "5  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "6  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╠═══╪═══╪═══╬═══╪═══╪═══╬═══╪═══╪═══╣\n"
					+ "7  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "8  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢\n"
					+ "9  ║ _ │ _ │ _ ║ _ │ _ │ _ ║ _ │ _ │ _ ║\n" + "   ╚═══╧═══╧═══╩═══╧═══╧═══╩═══╧═══╧═══╝");
			getUserInput(grid, sc); // calls the getUserInput method

			if (solveIt(grid, 0, 0)) {
				System.out.println(
						"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
				System.out.println("Solved Sudoku grid:\n");
				displayGrid(grid); // calls the displayGrid method

				while (true) {
					try {
						System.out.println("Do you want to play again? Input Y to play again or N to quit.\n");
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						loop = sc.next();

						if (loop.equalsIgnoreCase("Y")) {
							grid = new int[9][9];
							start = true;
							System.out.println("Let's play again!\n");
							System.out.println(
									"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
							break;
						} else if (loop.equalsIgnoreCase("N")) {
							System.out.println("Thank you so much for using our program!\n");
							System.out.println(
									"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
							start = false;
							break;
						} else {
							System.out.println(RED + "Invalid input. Enter Y to play again or N to quit.\n" + RESET);
							System.out.println(
									"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						}
					} catch (Exception e) {
						System.out.println(RED + "Invalid input. Enter Y to play again or N to quit.\n" + RESET);
						sc.nextLine();
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

					}
				}

			} else {
				System.out.println(RED + "Cannot solve this puzzle!\n" + RESET);
				System.out.println(
						"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

				// offers user option to use program again
				while (true) {
					try {
						System.out.println("\nDo you want to play again? Input Y to play again or N to quit.");
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						loop = sc.nextLine();

						if (loop.equalsIgnoreCase("Y")) {
							grid = new int[9][9];
							start = true;
							System.out.println("Let's play again! \n\n");
							System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n\n");
							break;
						} else if (loop.equalsIgnoreCase("N")) {
							System.out.println("Thank you for playing!");
							start = false;
							break;
						} else {
							System.out.println(RED + "Invalid input. Enter Y to play again or N to quit.\n" + RESET);
						}
					} catch (Exception e) {
						System.out.println(RED + "Invalid input. Enter Y to play again or N to quit.\n" + RESET);
						sc.nextLine();
					}
				}
			}
		}

		sc.close(); // closes Scanner object

	} // end of main method

	// declaration of getUserInput method
	public static void getUserInput(int[][] grid, Scanner sc) {

		// object declarations
		int input;
		final String RESET = "\u001B[0m";
		final String RED = "\u001B[31m";


		for (int row = 0; row < 9; row++) {

			for (int col = 0; col < 9; col++) {

				while (true) {
					try {
						System.out.print("\nEnter a number (1-9) for row " + (row + 1) + ", column " + (col + 1)
								+ " (or 0 to leave blank): \n\n");
						input = sc.nextInt();
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

						if (input < 0 || input > 9) {
							System.out.println(RED + "Invalid input.\n" + RESET);
							System.out.println(
									"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						} else if (!checkIt(grid, row, col, input)) {
							System.out.println(RED + 
									"You have already inputted that integer in the same row, column or 3x3 grid.\n" + RESET);
							System.out.println(
									"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						} else {
							grid[row][col] = input;
							break;
						}
					} catch (Exception e) {
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
						System.out.println(RED + "Invalid input.\n" + RESET);
						sc.nextLine();
						System.out.println(
								"~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");

					}
				}

				displayGrid(grid); // calls the displayGrid method

			}
		}

	} // end of getUserInput method

	// declaration of displayGrid method
	public static void displayGrid(int[][] grid) {

	    // variable declarations
	    int value;
	    String symbol;
	    final String BLUE = "\u001B[34m";
	    final String RESET = "\u001B[0m";

	    System.out.println("     1   2   3   4   5   6   7   8   9");
	    System.out.println("   ╔═══╤═══╤═══╦═══╤═══╤═══╦═══╤═══╤═══╗");

	    for (int row = 0; row < 9; row++) {
	        System.out.print((row + 1) + "  ║");

	        for (int col = 0; col < 9; col++) {
	            value = grid[row][col];
	            symbol = (value == 0) ? "_" : Integer.toString(value);

	            // Check if the number is original (non-zero) and change the color to red
	            if (value != 0) {
	                System.out.print(" " + symbol + " "); // ANSI escape code for red color
	            } else {
	                System.out.print(BLUE + " " + symbol + " " + RESET); // ANSI escape code for blue color
	            }

	            if (col % 3 == 2) {
	                System.out.print("║");
	            } else {
	                System.out.print("│");
	            }
	        }

	        System.out.println();

	        if (row % 3 == 2 && row != 8) {
	            System.out.println("   ╠═══╪═══╪═══╬═══╪═══╪═══╬═══╪═══╪═══╣");
	        } else if (row != 8) {
	            System.out.println("   ╟───┼───┼───╫───┼───┼───╫───┼───┼───╢");
	        }
	    }

	    System.out.println("   ╚═══╧═══╧═══╩═══╧═══╧═══╩═══╧═══╧═══╝\n");

	} // end of displayGrid method

	// declaration of solveIt method
	public static boolean solveIt(int[][] grid, int row, int col) {

		// variable declarations
		int num;

		// finished checking all rows so puzzle is solved
		if ((row == 8) && (col == 9)) {
			return true;
		}

		// finished checking current row (last column), advance to next row
		if (col == 9) {
			row++;
			col = 0;
		}

		// current cell has a non-zero value, advance to next cell on same row
		if (grid[row][col] != 0) {
			num = grid[row][col];

			if (checkIt(grid, row, col, num)) {
				return solveIt(grid, row, col + 1);
			}
		}

		// check for number from 1-9 in current cell
		for (num = 1; num <= 9; num++) {
			// check if number is valid
			if (checkIt(grid, row, col, num)) {
				// assign valid number to cell
				grid[row][col] = num;

				// advance to next cell on same row
				if (solveIt(grid, row, col + 1)) {
					return true;
				}
			}

			// fail the check, number is not valid
			// reset cell value and check with next number
			grid[row][col] = 0;
		}

		// puzzle is invalid, no solution
		return false;

	} // end of solveIt method

	// declaration of checkIt method
	public static boolean checkIt(int[][] grid, int row, int col, int num) {

		// variable declarations
		int startRow;
		int startCol;

		// check if the number is 0
		if (num == 0) {
			return true; // treat 0 as a valid number and return true
		}

		// check if the number already exists in the same row
		for (int i = 0; i < 9; i++) {
			if (grid[row][i] == num && i != col) {
				return false;
			}
		}

		// check if the number already exists in the same column
		for (int i = 0; i < 9; i++) {
			if (grid[i][col] == num && i != row) {
				return false;
			}
		}

		// check if the number already exists in the same 3x3 matrix
		startRow = 3 * (row / 3);
		startCol = 3 * (col / 3);
		for (int i = startRow; i < startRow + 3; i++) {
			for (int j = startCol; j < startCol + 3; j++) {
				if (grid[i][j] == num && (i != row || j != col)) {
					return false;
				}
			}
		}

		return true;
	} // end of checkIt method

} // end of SudokuSolver class