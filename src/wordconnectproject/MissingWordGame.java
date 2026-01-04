package wordconnectproject;

public class MissingWordGame implements GameLogic {
	StringBuffer questionWord;
	StringBuffer answerWord;

	WordManager wordsManager;

//  Constructor
	MissingWordGame(WordManager manager) {
		this.wordsManager = manager;
	}

//  validate user input with the question pattern
	boolean doesItCorrect(String word) {
		String[] questionLetter = questionWord.toString().split("");
		String[] answerLetter = word.toLowerCase().split("");
		for (int i = 0; i < questionLetter.length; i++) {
			if (!(questionLetter[i].equals("_") || answerLetter[i].equals(questionLetter[i]))) {
				return false;
			}
		}
		return true;
	}

//  validate the answer
	public boolean checkWord(String word) {
		if (wordsManager.hasWord(word)) {
			return true;
		} else {
			return false;
		}
	};

//  display in a box format
	private String printingStyle(String word) {
		String[] letter = word.toString().split("");
		StringBuilder sb = new StringBuilder();
		if (letter.length == 5) {
			sb.append("\n+---+---+---+---+---+\n");
			for (int i = 0; i < letter.length; i++) {
				sb.append("| ").append(letter[i]).append(" ");
			}
			sb.append("|\n");
			sb.append("+---+---+---+---+---+\n");
		} else if (letter.length == 4) {
			sb.append("\n+---+---+---+---+\n");
			for (int i = 0; i < letter.length; i++) {
				sb.append("| ").append(letter[i]).append(" ");
			}
			sb.append("|\n");
			sb.append("+---+---+---+---+\n");
		} else {
			sb.append("\n+---+---+---+\n");
			for (int i = 0; i < letter.length; i++) {
				sb.append("| ").append(letter[i]).append(" ");
			}
			sb.append("|\n");
			sb.append("+---+---+---+");
		}
		return sb.toString();

	}

//    Get answer
	String getAnswer() {
		return answerWord.toString();
	}

//  For displaying the question
	public String printQuestion(int length) {
		int[] tempIndex = new int[2];
		questionWord = new StringBuffer(wordsManager.pickRandomWord(length));
		answerWord = new StringBuffer(questionWord);
		tempIndex[0] = (int) (Math.random() * questionWord.length());
		questionWord.replace(tempIndex[0], tempIndex[0] + 1, "_");
		if (length > 3) {
			do {
				tempIndex[1] = (int) (Math.random() * questionWord.length());
			} while (tempIndex[0] == tempIndex[1]);
			questionWord.replace(tempIndex[1], tempIndex[1] + 1, "_");
		}
		return printingStyle(questionWord.toString());

	};
}
