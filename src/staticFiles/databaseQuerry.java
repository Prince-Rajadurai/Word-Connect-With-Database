package staticFiles;

public class databaseQuerry {

	public static final String GET_WORDS = "SELECT word FROM Words";

	public static final String FIND_USER = "SELECT * FROM Users WHERE userName=? AND password=AES_ENCRYPT(?,'key')";

	public static final String FIND_USERNAME = "SELECT * FROM Users WHERE userName=?";

	public static final String FIND_EMAIL = "SELECT * FROM Users WHERE email=?";

	public static final String GET_USER = "SELECT * from Users WHERE userName=?";

	public static final String UPDATE_PASSWORD = "UPDATE Users SET password=AES_ENCRYPT(?,'key') WHERE email=?";

	public static final String FIND_TOP_PLAYERS = "SELECT u.userName, MAX(r.score) AS highScore FROM Relations r JOIN Users u ON r.userID = u.userID WHERE r.gameId = ? GROUP BY r.userID ORDER BY highScore DESC LIMIT 3;";

	public static final String GET_HIGH_SCORE = "SELECT score FROM Relations WHERE userID=? AND gameId=? ORDER BY score DESC";

	public static final String ADD_USER = "INSERT INTO Users (userName, password, email) VALUES (?,AES_ENCRYPT(?,'key'),?)";

	public static final String ADD_SCORE_INFO = "INSERT INTO Relations VALUES (?,?,?)";
}
