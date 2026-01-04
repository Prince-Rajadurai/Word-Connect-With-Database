package wordconnectproject;

import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static staticFiles.Color.*;

public class Game {

	static Logger log = LogManager.getLogger();

	int score;
	int noOfAttempts;
	int gameMode = 0;

	User user;
	WordManager wordManager = new WordManager();
	DataManager userManager = new DataManager();

	MissingWordGame wordle = new MissingWordGame(wordManager);
	ScrabbleGame scrabble = new ScrabbleGame(wordManager);

	void startGame(Scanner sc, Game game) {
		score = 0;
		noOfAttempts = 0;
		int questionNumber = 1;

		switch (gameMode) {
		case 1:
			log.info("Missing Letter Game Started");
			System.out.println(BLUE + "===========================================\n" + "|   " + CYAN
					+ "Enter the Word with Missing Letters" + BLUE + "   |\n"
					+ "===========================================\n" + RESET);

			sc.nextLine();

			while (noOfAttempts != 5) {

				System.out.println(BLUE + "-------------------------" + RESET);

				int length;

				if (score <= 3000) {
					length = 3;
				} else if (score <= 7000) {
					length = 4;
				} else {
					length = 5;
				}

				System.out.println(PURPLE + "Wordle " + questionNumber + ": " + RESET + wordle.printQuestion(length));
				log.info("Question is printed");
				System.out.println();

				String answer = "";

				boolean exitGame = false;

				while (true) {

					System.out.print(CYAN + "Your Answer: " + RESET);
					answer = sc.nextLine();

					log.info("User Answer: " + answer);

					try {
						if (numberCheck(answer)) {

							System.out.println(BLUE + "-------------------------" + RESET);
							System.out.println();

							noOfAttempts = 5;
							log.info("User Forcefully Exited");
							exitGame = true;

							break;
						}
					} catch (Exception e) {
					}

					if (answer.length() != length) {
						System.out.println(RED + "\n! Your Answer Length does not Match the Question !\n" + RESET);
						log.trace("User answer is not match the questions length");
						continue;
					}

					if (!wordle.doesItCorrect(answer)) {
						System.out.println(RED + "\n! Your Answer does not Belong to the Question !\n" + RESET);
						log.trace("User answer does not belong to the question");
						continue;
					}

					break;

				}

				if (exitGame) {
					break;
				}

				if (wordle.checkWord(answer)) {

					System.out.println(GREEN + "Congratulations! You guessed the correct word." + RESET);

					score += answer.length() * 100;

					System.out.println(BRIGHT_YELLOW + "Your Score: " + RESET + score);

					log.info("User guessed the correct word");

				} else {

					System.out.println(RED + "Incorrect it was " + wordle.getAnswer() + "! Try Again." + RESET);

					noOfAttempts++;

					System.out.println(CYAN + "Attempts Left: " + RESET + (5 - noOfAttempts));

					log.info("User guessed an wrong word");
				}
				;

				questionNumber++;

				System.out.println(BLUE + "-------------------------" + RESET);

				System.out.println(RED + "\n(Enter any number for exiting the game)\n" + RESET);
			}

			System.out.println(endGame());

			if (score != 0) {
				game.userManager.updateScore(game.user.getUserId(), gameMode, score);
				log.warn("User Score: "+score+" (Updated)");
			}

			if (game.user.getMissingLetterHighScore() < score) {
				game.user.setMissingLetterHighScore(score);
			}

			break;

		case 2:
			log.info("Scrabble Game Started");
			System.out.println(BLUE + "===========================================\n" + "|     " + CYAN
					+ "Create Words with These Letters" + BLUE + "     |\n"
					+ "===========================================\n" + RESET);

			scrabble.pickRandomLetters(5);

			sc.nextLine();

			while (true) {
				System.out.println(BLUE + "-------------------------" + RESET);

				System.out.println(scrabble.printQuestion(5));
				log.info("Question is printed");

				System.out.print(BRIGHT_CYAN + "Your Word " + questionNumber + ": " + RESET);

				String answer = sc.nextLine();
				log.info("User Answer: "+answer);

				try {
					if (numberCheck(answer)) {

						System.out.println(BLUE + "-------------------------" + RESET);

						log.info("User Forcefully Exited");

						System.out.println();

						break;
					}
				} catch (NumberFormatException e) {
				}

				if (scrabble.doesItContain(answer)) {
					System.out.println(RED + "! You already entered this word !" + RESET);
					log.trace("User already entered this word");
					continue;
				}

				if (!scrabble.letterCheck(answer)) {
					System.out.println(RED + "! Word contains letters not in your tiles !" + RESET);
					log.trace("User used the letters that is not printed in question");
					continue;
				}

				if (!scrabble.checkWord(answer)) {
					System.out.println(RED + "! Given word is invalid !" + RESET);
					log.trace("User entered an Invalid word");
					continue;
				}

				score += answer.length() * 100;
				System.out.println(GREEN + "Correct Word! Your Score: " + RESET + score);

				questionNumber++;

				System.out.println(BLUE + "-------------------------" + RESET);

				System.out.println(RED + "\n(Enter any number for exiting the game)\n" + RESET);

			}
			System.out.println(endGame());

			if (score != 0) {
				game.userManager.updateScore(game.user.getUserId(), gameMode, score);
				log.warn("User Score: "+score+" (Updated)");
			}

			if (game.user.getScrabbleHighScore() < score) {
				game.user.setScarbbleHighScore(score);
			}

			break;

		default:
			break;
		}
	};

	boolean numberCheck(String num) {
		return (Integer.parseInt(num) > 0 || Integer.parseInt(num) <= 0);
	}

	String endGame() {
		log.info("Game completed");
		return RED + "======================================\n" + "|            " + BRIGHT_YELLOW + " GAME OVER ! "
				+ RED + "           |\n" + "======================================\n" + BLUE + "|     " + BRIGHT_CYAN
				+ "Your Final Score is : " + BRIGHT_YELLOW + String.format("%04d", score) + BLUE + "     |\n"
				+ "======================================\n" + RESET;

	};

	void selectMode(int choice) {
		gameMode = choice;
	};
}
