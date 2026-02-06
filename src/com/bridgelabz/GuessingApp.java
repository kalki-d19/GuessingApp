package com.bridgelabz;

import java.util.Scanner;

public class GuessingApp {

	public static void main(String[] args)throws InvalidInputException {
		
		
		Scanner scanner = new Scanner(System.in);
		boolean restart;

		System.out.println("===========================");
		System.out.println("Welcome to the Guessing App");
		System.out.println("===========================\n");
		
		do {
			System.out.println("Enter the Player Name : ");
			String player = scanner.nextLine();

			GameConfig gameConfig = new GameConfig();
			gameConfig.showRules();

			int attempts = 0;
			int hintsUsed = 0;

			boolean win = false;
			
			while(attempts < gameConfig.getMaxAttempts()) {
				System.out.println("Enter Your Guess:");
				int guess = ValidationService.validateInput(scanner.nextLine());
				attempts++;
				String result = GuessValidator.validateGuess(guess,gameConfig.getTargetNumber());
				
				if(!"CORRECT".equals(result)&&hintsUsed<gameConfig.getTargetNumber()) {
					hintsUsed++;
					System.out.println(HintService.generateHint(gameConfig.getTargetNumber(),hintsUsed));
				}
				
				System.out.println(result);
				
				if("CORRECT".equals(result)) {
					break;
				}
				
			}
			StorageService.saveResult(player, attempts, win);
			
			restart = GameController.restartGame(scanner);
		}while(restart);
	}
}
