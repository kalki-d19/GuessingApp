package com.bridgelabz;

import java.util.Scanner;

public class GuessingApp {

	public static void main(String[] args) {
		System.out.println("Welcome to the Guessing App");
		GameConfig gameConfig = new GameConfig();
		gameConfig.showRules();
		
		
		Scanner scanner = new Scanner(System.in);
		int attempts = 0;
		
		while(attempts < gameConfig.getMaxAttempts()) {
			System.out.println("Enter Your Guess:");
			int guess = scanner.nextInt();
			attempts++;
			int hintsUsed = 0;
			String result = GuessValidator.validateGuess(guess,gameConfig.getTargetNumber());
			System.out.println(result);
			
			if(!"CORRECT".equals(result)&&hintsUsed<gameConfig.getTargetNumber()) {
				hintsUsed++;
				System.out.println(HintService.generateHint(gameConfig.getTargetNumber(),hintsUsed));
			}
			
			if("CORRECT".equals(result)) {
				break;
			}
			
		}
	}
}
