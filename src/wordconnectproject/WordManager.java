package wordconnectproject;

import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WordManager {
	static Logger log = LogManager.getLogger();
	DataManager manager = new DataManager();
	
	ArrayList<String> wordsList = new ArrayList<>();

	void storeWords() {
		if (manager.getWords() != null) {
			wordsList = manager.getWords();
		} else {
            log.fatal("Failed to load words data");
		}
	}

	boolean hasWord(String word) {
		return wordsList.contains(word.toLowerCase());
	};

	String pickRandomWord(int length) {
		while (true) {
			int index = (int) (Math.random() * wordsList.size());
			String word = wordsList.get(index);
			if (word.length() == length) {
				return word;
			}
		}
	};

}
