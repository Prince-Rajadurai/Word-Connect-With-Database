package wordconnectproject;

import static staticFiles.Color.*;

public class User {
	private int userId;
	private String userName;
	private String email;
	private long missingLetterHighScore;
	private long scrabbleHighScore;

	User(int userId, String userName, String email, int missingLetterHighScore, int scrabbleHighScore) {
		this.userName = userName;
		this.userId = userId;
		this.email = email;
		this.missingLetterHighScore = missingLetterHighScore;
		this.scrabbleHighScore = scrabbleHighScore;
	}

	int getUserId() {
		return userId;
	}

	String getUserName() {
		return userName;
	}

	String getEmail() {
		return email;
	}

	String viewProfile() {
		return RED + "====================================\n" + "|           " + BRIGHT_YELLOW + "USER DETAILS" + RED
				+ "           |\n" + "====================================\n\n" + RESET +

				BRIGHT_CYAN + "User Name          : " + BLUE + userName + "\n\n" + BRIGHT_CYAN + "E-mail             : "
				+ BLUE + email + "\n\n" + BRIGHT_CYAN + "Wordle High Score  : " + BRIGHT_YELLOW + missingLetterHighScore
				+ "\n\n" + BRIGHT_CYAN + "Scrabble High Score: " + BRIGHT_YELLOW + scrabbleHighScore + "\n\n" +

				RED + "====================================\n" + RESET;
	};

	void setScarbbleHighScore(long score) {
		scrabbleHighScore = score;
	};

	long getScrabbleHighScore() {
		return scrabbleHighScore;
	};

	void setMissingLetterHighScore(long score) {
		missingLetterHighScore = score;
	};

	long getMissingLetterHighScore() {
		return missingLetterHighScore;
	};

	String printMissingLetterHighScore() {
		return RED + "======================================\n" + "|             " + BRIGHT_YELLOW + "HIGH SCORE" + RED
				+ "             |\n" + "======================================\n" + BLUE + "|    " + BRIGHT_CYAN
				+ "Missing Letters Score : " + BRIGHT_YELLOW + String.format("%04d", getMissingLetterHighScore()) + BLUE
				+ "    |\n" + "======================================\n" + RESET;
	}

	String printScrabbleHighScore() {
		return RED + "======================================\n" + "|             " + BRIGHT_YELLOW + "HIGH SCORE" + RED
				+ "             |\n" + "======================================\n" + BLUE + "|        " + BRIGHT_CYAN
				+ "Scrabble Score : " + BRIGHT_YELLOW + String.format("%04d", getScrabbleHighScore()) + BLUE
				+ "       |\n" + "======================================\n" + RESET;
	}

}
