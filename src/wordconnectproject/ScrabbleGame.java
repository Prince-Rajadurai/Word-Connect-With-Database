package wordconnectproject;

import java.util.ArrayList;

public class ScrabbleGame implements GameLogic {
	ArrayList<String> answerWords = new ArrayList<>();
	String[] letter;
	String[] normalLetter = { "B", "C", "D", "F", "G", "H", "L", "M", "P", "R", "S", "T" };
	String[] epicLetter = { "X", "Y", "Z", "V", "Q", "J", "K", "W", "N" };
	String[] vowelsLetter = { "A", "E", "I", "O", "U" };
	WordManager wordsManager;

//  Constructor
	ScrabbleGame(WordManager manager) {
		this.wordsManager = manager;
	}

//  for picking 5 random letters
	public void pickRandomLetters(int length) {
		letter = new String[length];
		for (int i = 0; i < length; i++) {
			String tempLetter;
			do {
				if (i < 2) {
					tempLetter = vowelsLetter[(int) (Math.random() * vowelsLetter.length)];
				} else if (i < 3) {
					tempLetter = epicLetter[(int) (Math.random() * epicLetter.length)];
				} else {
					tempLetter = normalLetter[(int) (Math.random() * normalLetter.length)];
				}
			} while (contains(letter, tempLetter, i));

			letter[i] = tempLetter;
		}
	};

// check whether a letter already exists in the array
	private boolean contains(String[] arr, String l, int index) {
		for (int i = 0; i < index; i++) {
			if (l.equals(arr[i])) {
				return true;
			}
		}
		return false;
	}

//  verify user word uses only the given letters
	public boolean letterCheck(String word) {
		String[] letterArr = word.split("");
		for (String s : letterArr) {
			if (!containsLetter(s)) {
				return false;
			}
		}
		return true;
	}

//  validate the answer
	public boolean checkWord(String word) {
		if (wordsManager.hasWord(word)) {
			answerWords.add(word.toLowerCase());
			return true;
		} else {
			return false;
		}
	};

//  check whether the word is already guessed by the user
	public boolean doesItContain(String word) {
		return answerWords.contains(word.toLowerCase());
	}

//  check if a single letter exists in the current letter array
	boolean containsLetter(String s) {
		for (int i = 0; i < letter.length; i++) {
			if (letter[i].equalsIgnoreCase(s)) {
				return true;
			}
		}
		;
		return false;
	}

//  display question in a box format
	public String printQuestion(int length) {
		StringBuilder sb = new StringBuilder();

		sb.append("+---+---+---+---+---+\n");
		for (int i = 0; i < letter.length; i++) {
			sb.append("| ").append(letter[i]).append(" ");
		}
		sb.append("|\n");
		sb.append("+---+---+---+---+---+\n");

		return sb.toString();
	}

}
