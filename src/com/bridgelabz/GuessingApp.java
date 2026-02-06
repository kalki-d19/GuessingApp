package com.bridgelabz;

import java.util.Scanner;

public class GuessingApp {

	public static void main(String[] args)throws InvalidInputException {
		System.out.println("Welcome to the Guessing App");
		GameConfig gameConfig = new GameConfig();
		gameConfig.showRules();
		
		int hintsUsed = 0;

		Scanner scanner = new Scanner(System.in);
		int attempts = 0;
		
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
	}
}
