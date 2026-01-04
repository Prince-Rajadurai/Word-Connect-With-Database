package wordconnectproject;

import java.sql.Connection;

import static staticFiles.databaseQuerry.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static staticFiles.Color.*;

public class DataManager {

	static Logger log = LogManager.getLogger();

//	Sing In / Sign Up Logic

	boolean validateUser(String userName, String password) {
		return exists(FIND_USER, new String[] { userName, password});
	}

	boolean validateUserName(String userName) {
		return exists(FIND_USERNAME, new String[] { userName });
	}

	boolean validateEmail(String email) {
		return exists(FIND_EMAIL, new String[] { email });
	}

	boolean exists(String querry, String[] arr) {
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(querry);
			
			for (int i = 0; i < arr.length; i++) {
				ps.setString(i + 1, arr[i]);
			}

			return ps.executeQuery().next();

		} catch (SQLException e) {
			log.error(e.getMessage());
			return false;
		}
	}

//	Get user

	String[] getUser(String userName) {

		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(GET_USER);
			
			ps.setString(1, userName);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return new String[] { rs.getString("userID"), rs.getString("userName"), rs.getString("email"),
						Integer.toString(getHighScore(rs.getInt("userID"), 1)),
						Integer.toString(getHighScore(rs.getInt("userID"), 2)) };
			}

		} catch (SQLException e) {
			log.error(e.getMessage());
			
		}
		return null;

	}

//	Get Highscore

	int getHighScore(int userId, int gameId) {
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(GET_HIGH_SCORE);
			
			ps.setInt(1, userId);
			ps.setInt(2, gameId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getInt("score");
			}
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
		return 0;

	}

//	Add User

	String addUser(String userName, String password, String email) {
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(ADD_USER);
			
			ps.setString(1, userName);
			ps.setString(2, password);
			ps.setString(3, email);
			ps.executeUpdate();

			return GREEN + "User Registered Successfully!, You can now Sign In." + RESET;

		} catch (SQLException e) {
			log.error(e.getMessage());
		}

		return null;
	}

//	Update User

	void updateScore(int userId, int gameId, int score) {
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(ADD_SCORE_INFO);

			ps.setInt(1, userId);
			ps.setInt(2, gameId);
			ps.setInt(3, score);

			ps.executeUpdate();

		} catch (SQLException e) {
			log.error(e.getMessage());
		}

	};

//	Leaderboard

	String missingWordLeaders() {
		return leaderboard(1, "MISSING WORD LEADERBOARD");
	}

	String scrabbleLeaders() {
		return leaderboard(2, "THE SCRABBLE LEADERBOARD");
	}

	String leaderboard(int gameId, String title) {
		StringBuilder result = new StringBuilder();

		result.append(BLUE + "\n==========================================\n" + "|        " + BRIGHT_YELLOW
				+ title + BLUE + "        |\n" + "==========================================\n\n" + BLUE);

		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(FIND_TOP_PLAYERS);

			ps.setInt(1, gameId);
			ResultSet rs = ps.executeQuery();
			int rank = 1;
			
			while (rs.next()) {
				result.append(BRIGHT_YELLOW).append(rank++).append(". ").append(BRIGHT_CYAN)
						.append(rs.getString("userName")).append(" : ").append(WHITE)
						.append(rs.getInt("highScore")).append("\n\n");
			}

			return result.append(BLUE + "==========================================\n" + RESET).toString();

		} catch (SQLException e) {
			log.error(e.getMessage());
		}

		return null;

	}

//	Reset Password

	boolean resetPassword(String email, String newPassword) {
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(UPDATE_PASSWORD);
			
			ps.setString(1, newPassword);
			ps.setString(2, email);
			
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
		return false;
	}

//	Get Word

	ArrayList<String> getWords() {
		ArrayList<String> words = new ArrayList<>();
		try {
			Connection con = DatabaseConnector.getConnection();
			PreparedStatement ps = con.prepareStatement(GET_WORDS);
			
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				words.add(rs.getString("word").toLowerCase());
			}
			
			return words;
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
		return null;

	}
}
