package wordconnectproject;

import java.util.InputMismatchException;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

import static staticFiles.Color.*;

public class WordConnectApp {
	static Logger log = LogManager.getLogger();

	public static void main(String args[]) {
		ThreadContext.put("userId", "guest");

		log.info("WordConnect application started");

		Scanner sc = new Scanner(System.in);
		Game game = new Game();
		int choice = 0;

		game.wordManager.storeWords();
		log.info("Word repository loaded successfully");

		boolean reLogin = false;

		do {
			reLogin = false;
			boolean signIn = false;

			// Sign In or Sign Up Loop
			while (!signIn) {
				System.out.println(BLUE + "\n======================================\n" + "|       " + BRIGHT_CYAN
						+ "Welcome to Word Connect" + BLUE + "      |\n" + "|                " + BRIGHT_CYAN + "Game"
						+ BLUE + "                |\n" + "======================================\n" + RESET);

				System.out
						.println(printMenu("Please Sign In / Sign Up:", new String[] { "Sign In", "Sign Up", "Exit" }));
				log.info("Displaying Sign In / Sign Up menu");

				while (true) {
					try {
						System.out.print(BRIGHT_CYAN + "Your Option: " + RESET);
						choice = sc.nextInt();
						break;

					} catch (InputMismatchException e) {
						log.warn("Invalid menu input entered (non-numeric value)");
						System.out.println(RED + "! Please Enter the Index !" + RESET);
						sc.nextLine();
					}
				}
				;

				sc.nextLine();
				System.out.println();

				if (choice == 1) {
					System.out.println(BLUE + "----------------------------------" + RESET);

					System.out.print(BRIGHT_CYAN + "Enter Username: " + RESET);
					String userName = sc.nextLine();

					log.info("User attempting to sign In");
					System.out.print(BRIGHT_CYAN + "Enter Password: " + RESET);

					String password = sc.nextLine();

					if (game.userManager.validateUser(userName, password)) {
						signIn = true;
						String[] userDetails = game.userManager.getUser(userName);

						game.user = new User(Integer.parseInt(userDetails[0]), userDetails[1], userDetails[2],
								Integer.parseInt(userDetails[3]), Integer.parseInt(userDetails[4]));
						ThreadContext.put("userId", String.valueOf(game.user.getUserId()));
						log.info("User signed in successfully");
						System.out.println(GREEN + "Signed In Successfully !" + RESET);

					} else {
						log.trace("User failed to sign In due to invalid username or password");
						System.out.println(RED + "! Invalid Username or Password !" + RESET);

						System.out.print(BRIGHT_YELLOW + "\nDid you forgot your password? (Y/N): " + RESET);
						String forgot = sc.nextLine();

						System.out.println();

						if (forgot.equalsIgnoreCase("Y")) {
							System.out.print(BRIGHT_CYAN + "Enter your email to reset password: " + RESET);
							String email = sc.nextLine();
							log.info("Password reset requested");

							if (game.userManager.validateEmail(email)) {
								System.out.print(BRIGHT_CYAN + "Enter Your New password: " + RESET);
								String newPassword = sc.nextLine();

								while (newPassword.length() < 8) {
									log.trace("User entered an password less than 8 character");
									System.out.println(RED + "! Password must be atleast 8 characters long !" + RESET);
									System.out.print(BRIGHT_CYAN + "Re-Enter password: " + RESET);
									newPassword = sc.nextLine();
								}
								;

								if (game.userManager.resetPassword(email, newPassword)) {
									log.info("Password reset successful");
									System.out.println(
											GREEN + "Password Changed Successfully, Now you can Login !" + RESET);

								} else {
									log.error("Password reset failed due to system error");
									System.out.println(RED + "! Failed to change password. Please try again." + RESET);

								}

							} else {
								log.warn("Password reset failed. Email not found");
								System.out.println(RED + "! Email does not Exist, Try again !" + RESET);

							}

						} else if (forgot.equalsIgnoreCase("N")) {
							System.out.println(RED + "! Please try Signing in Again !" + RESET);

						}
					}

					System.out.println(BLUE + "----------------------------------\n" + RESET);

				} else if (choice == 2) {

					System.out.println(BLUE + "----------------------------------" + RESET);
					System.out.print(BRIGHT_CYAN + "Enter Email: " + RESET);
					String email = sc.nextLine();

					while (true) {
						if (!((email.endsWith("@gmail.com") || email.endsWith("@zohocorp.com")))
								&& (email.equals(email.toLowerCase()))) {
							log.trace("User entered an invalid email format");
							System.out.println(RED + "! Invalid Email Format !" + RESET);
							System.out.print(BRIGHT_CYAN + "Re-Enter Email: " + RESET);
							email = sc.nextLine();

						} else {
							if (game.userManager.validateEmail(email)) {
								log.warn("Registration failed. Email already exists");
								System.out.println(RED
										+ "! E-mail address already exists, Try again with Different E-mail !" + RESET);
								System.out.print(BRIGHT_CYAN + "Re-Enter Email: " + RESET);
								email = sc.nextLine();

							} else {
								break;
							}
						}
					}
					;

					System.out.print(BRIGHT_CYAN + "Enter Username: " + RESET);
					String userName = sc.nextLine();

					while (true) {
						if (userName.length() < 4) {
							log.trace("User entered an username less than 4 character");
							System.out.println(RED + "! Username must be at least 4 characters long !" + RESET);
							System.out.print(BRIGHT_CYAN + "Re-Enter User	Logger log=\n" + "name: " + RESET);
							userName = sc.nextLine();

						} else {
							if (game.userManager.validateUserName(userName)) {
								log.warn("Registration failed. Username already exists");
								System.out.println(
										RED + "! Username already exists, Try again with Different UserName !" + RESET);
								System.out.print(BRIGHT_CYAN + "Re-Enter Username: " + RESET);
								userName = sc.nextLine();

							} else {
								break;
							}
						}
					}
					;
					log.info("New user registration attempt");

					System.out.print(BRIGHT_CYAN + "Enter Password: " + RESET);
					String password = sc.nextLine();

					while (password.length() < 8) {
						log.trace("User entered an password less than 8 character");
						System.out.println(RED + "! Password must be atleast 8 characters long !" + RESET);
						System.out.print(BRIGHT_CYAN + "Re-Enter password: " + RESET);
						password = sc.nextLine();

					}
					;

					System.out.println(game.userManager.addUser(userName, password, email));
					log.info("User registered successfully");

					System.out.println(BLUE + "----------------------------------\n" + RESET);

				} else if (choice == 3) {

					System.out.println(BLUE + "======================" + RESET + "\n" + BLUE + "|" + BRIGHT_CYAN
							+ " Welcome Back Soon! " + BLUE + "|" + RESET + "\n" + BLUE + "======================\n"
							+ RESET);
					log.info("WordConnect application terminated");
					ThreadContext.clearAll();
					break;

				} else {
					log.trace("User entered an invalid index");
					System.out.println(RED + "! Enter an Valid Index !" + RESET);
				}

			}
			int option = 0;

			// Gaming Loop
			while (signIn) {

				System.out.println(BLUE + "\n======================================\n" + "|          " + BRIGHT_CYAN
						+ "Select Game Mode" + BLUE + "          |\n" + "======================================\n"
						+ RESET);

				System.out.println(printMenu("Choose an option:", new String[] { "Games", "View Profile", "Logout" }));
				log.info("User entered main game menu");

				while (true) {
					try {
						System.out.print(BRIGHT_CYAN + "Your Option: " + RESET);
						option = sc.nextInt();
						break;
					} catch (InputMismatchException e) {
						log.trace("User entered an invalid index");
						System.out.println(RED + "! Please Enter the Index !" + RESET);
						sc.nextLine();
					}
				}
				;
				System.out.println(BLUE + "----------------------------------\n" + RESET);


				System.out.println();

				switch (option) {
				case 1:
					
					log.info("User entered games menu");

					int gameChoice = 0;
					while (gameChoice != 3) {
						System.out.println(BLUE + "\n======================================\n" + "|           "
								+ BRIGHT_CYAN + "Select the Game" + BLUE + "          |\n"
								+ "======================================\n" + RESET);

						System.out.println(printMenu("Choose an option:",
								new String[] { "Find Missing Letters", "Scrabble", "Back" }));

						while (true) {
							try {
								System.out.print(BRIGHT_CYAN + "Your Option: " + RESET);
								gameChoice = sc.nextInt();
								break;
							} catch (InputMismatchException e) {
								log.warn("User entered an invalid index");
								System.out.println(RED + "! Please Enter the Index !" + RESET);
								sc.nextLine();
							}
						}
						;
						System.out.println(BLUE + "----------------------------------\n" + RESET);


						log.info("Game mode selected: "+gameChoice);

						int gameOption = 0;

						game.selectMode(gameChoice);

						sc.nextLine();

						switch (gameChoice) {
						case 1:
							while (gameOption != 4) {
								System.out.println(BLUE + "\n======================================\n" + "|        "
										+ BRIGHT_CYAN + "Find Missing Letters" + BLUE + "        |\n"
										+ "======================================\n" + RESET);

								System.out.println(printMenu("Select the option:",
										new String[] { "Play", "High Score", "Leaderboard", "Back" }));
								log.info("Find Missing Letter menu displayed");

								while (true) {
									try {
										System.out.print(BRIGHT_CYAN + "Your Option: " + RESET);
										gameOption = sc.nextInt();
										break;
									} catch (InputMismatchException e) {
										log.trace("User entered an invalid index");
										System.out.println(RED + "! Please Enter the Index !" + RESET);
										sc.nextLine();
									}

								}
								;
								System.out.println(BLUE + "----------------------------------\n" + RESET);

								switch (gameOption) {
								case 1:
									game.startGame(sc, game);
									break;

								case 2:
									System.out.println("\n" + game.user.printMissingLetterHighScore());
									log.info("High Score viewed for game mode: "+ gameChoice);
									break;

								case 3:
									System.out.println(game.userManager.missingWordLeaders());
									log.info("Leaderboard viewed for game mode: "+ gameChoice);
									break;

								case 4:
									break;

								default:
									System.out.println(RED + "! Enter an Valid Option !" + RESET);
									break;
								}
							}
							break;
						case 2:
							while (gameOption != 4) {
								System.out.println(BLUE + "\n======================================\n" + "|            "
										+ BRIGHT_CYAN + "Scrabble Game" + BLUE + "           |\n"
										+ "======================================\n" + RESET);

								System.out.println(printMenu("Select the option:",
										new String[] { "Play", "High Score", "Leaderboard", "Back" }));
								
								log.info("Scrabble game menu displayed");

								while (true) {
									try {
										System.out.print(BRIGHT_CYAN + "Your Option: " + RESET);
										gameOption = sc.nextInt();
										break;
									} catch (InputMismatchException e) {
										log.trace("User entered an invalid index");
										System.out.println(RED + "! Please Enter the Index !" + RESET);
										sc.nextLine();
									}
								}
								System.out.println(BLUE + "----------------------------------\n" + RESET);


								switch (gameOption) {
								case 1:
									game.startGame(sc, game);
									break;

								case 2:
									System.out.println("\n" + game.user.printScrabbleHighScore());
									log.info("High Score viewed for game mode: "+ gameChoice);
									break;

								case 3:
									System.out.println(game.userManager.scrabbleLeaders());
									log.info("Leaderboard viewed for game mode: "+ gameChoice);
									break;

								case 4:
									break;

								default:
									System.out.println(RED + "! Enter an Valid Option !" + RESET);
									break;
								}
							}
							break;

						case 3:
							break;

						default:
							System.out.println(RED + "! Enter an Valid Option !" + RESET);
							break;
						}
					}
					break;

				case 2:
					System.out.println(game.user.viewProfile());
					log.info("User Viewed his profile");
					System.out.println();
					break;

				case 3:
					signIn = false;
					reLogin = true;
					log.info("User logged out");
					ThreadContext.put("userId", "guest");
					game.user=null;
					break;

				default:
					log.trace("User entered an invalid index");
					System.out.println(RED + "! Enter an Valid Option !" + RESET);
					break;
				}

			}
		} while (reLogin);
		if (choice != 3) {
			System.out.println(BLUE + "======================" + RESET + "\n" + BLUE + "|" + BRIGHT_CYAN
					+ " Welcome Back Soon! " + BLUE + "|" + RESET + "\n" + BLUE + "======================\n" + RESET);
			log.info("WordConnect application terminated");
			ThreadContext.clearAll();
		}

	};

	private static String printMenu(String title, String[] options) {

		StringBuilder menu = new StringBuilder();

		menu.append(PURPLE).append(title).append(":").append(RESET).append("\n");

		for (int i = 0; i < options.length; i++) {
			menu.append(BRIGHT_YELLOW).append(" ").append(i + 1).append(".").append(BLUE).append(" ").append(options[i])
					.append("\n");
		}

		return menu.toString();
	}

}
