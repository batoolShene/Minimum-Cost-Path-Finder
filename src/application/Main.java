package application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Main extends Application {
	static int numOfCities;
	static String startCity, endCity;
	static ComboBox<String> start = new ComboBox<String>();
	static ComboBox<String> end = new ComboBox<String>();
	Scene scene;
	String fromChoice, toChoice;

	@Override
	public void start(Stage primaryStage) {
		try {
			int[][] table = readAndFill(); // dp table
			Font font = new Font("Times New Roman", 20);
			// main scene
			Label error = new Label();
			error.setFont(font);
			error.setVisible(false);
			Label fromLabel = new Label("Traveling From ");
			fromLabel.setFont(font);
			Label toLabel = new Label("To ");
			toLabel.setFont(font);
			start.getItems().clear();
			end.getItems().clear();
			// start combo box will have all cities
//			start.getItems().addAll("Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End");
//			start.setStyle("-fx-border-color: DARKGREEN;");
//			end.setStyle("-fx-border-color: DARKGREEN;");
//			/*
//			 * end combo box will have the cities according to start value, you cannot move
//			 * backward or in the same stage
//			 */
//			start.setOnAction(r -> {
//				String choice = start.getValue();
//				if (choice.equals("Start")) {
//					end.getItems().clear();
//					end.getItems().addAll("Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "A") {
//					end.getItems().clear();
//					end.getItems().addAll("D", "E", "F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "B") {
//					end.getItems().clear();
//					end.getItems().addAll("D", "E", "F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "C") {
//					end.getItems().clear();
//					end.getItems().addAll("D", "E", "F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "D") {
//					end.getItems().clear();
//					end.getItems().addAll("F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "E") {
//					end.getItems().clear();
//					end.getItems().addAll("F", "G", "H", "I", "J", "K", "L", "End");
//				}
//				if (choice == "F") {
//					end.getItems().clear();
//					end.getItems().addAll("J", "K", "L", "End");
//				}
//				if (choice == "G") {
//					end.getItems().clear();
//					end.getItems().addAll("J", "K", "L", "End");
//				}
//				if (choice == "H") {
//					end.getItems().clear();
//					end.getItems().addAll("J", "K", "L", "End");
//				}
//				if (choice == "I") {
//					end.getItems().clear();
//					end.getItems().addAll("J", "K", "L", "End");
//				}
//				if (choice == "J") {
//					end.getItems().clear();
//					end.getItems().addAll("End");
//				}
//				if (choice == "K") {
//					end.getItems().clear();
//					end.getItems().addAll("End");
//				}
//				if (choice == "L") {
//					end.getItems().clear();
//					end.getItems().addAll("End");
//				}
//				if (choice == "End") {
//					end.getItems().clear();
//					end.getItems().addAll("End");
//				}
//			});
			Button compute = new Button("Find Min Cost Path"); // to show minimum cost and minimum path
			Button viewTable = new Button("View DP Table"); // to show the dp table
			Button ViewAll = new Button("View Altarnative Solutions"); // to show all possible solutions
			compute.setFont(font);
			viewTable.setFont(font);
			ViewAll.setFont(font);
			ViewAll.setVisible(false);
			compute.setStyle("-fx-border-color: DARKGREEN;");
			viewTable.setStyle("-fx-border-color: DARKGREEN;");
			ViewAll.setStyle("-fx-border-color: DARKGREEN;");
			Label minCost = new Label("Min Cost = ");
			minCost.setFont(font);
			minCost.setVisible(false);
			TextField minCostLabel = new TextField();
			minCostLabel.setEditable(false);
			minCostLabel.setFont(font);
			minCostLabel.setVisible(false);
			Label minPath = new Label("Min Cost Path = ");
			minPath.setVisible(false);
			minPath.setFont(font);
			TextField minPathLabel = new TextField();
			minPathLabel.setVisible(false);
			minPathLabel.setFont(font);
			minPathLabel.setEditable(false);
			HBox h0 = new HBox();
//			h0.getChildren().addAll(fromLabel, toLabel);
			h0.setSpacing(20);
			h0.setAlignment(Pos.CENTER);
			HBox h1 = new HBox();
			h1.getChildren().addAll(minCost, minCostLabel);
			h1.setSpacing(20);
			h1.setAlignment(Pos.CENTER);
			HBox h2 = new HBox();
			h2.getChildren().addAll(minPath, minPathLabel);
			h2.setSpacing(20);
			h2.setAlignment(Pos.CENTER);
			VBox v0 = new VBox();
			v0.setAlignment(Pos.CENTER);
			v0.setSpacing(15);
			v0.setBackground(new Background(
					new BackgroundFill(Color.DARKSEAGREEN, CornerRadii.EMPTY, javafx.geometry.Insets.EMPTY)));
			v0.getChildren().addAll(error, compute, h1, h2, viewTable, ViewAll);

//			VBox v00 = v0.;
//			VBox v000 = v0;
			compute.setOnAction(n -> {
				fromChoice = start.getValue();
				toChoice = end.getValue();
				// error displaying
				if (startCity == null || endCity == null) {
					error.setVisible(true);
					error.setText("Choose from and where you want to go");
				} else {
					// make cost and path features visible and set their values
					minCost.setVisible(true);
					minCostLabel.setVisible(true);
					minCostLabel.setText(Integer.toString(minCost(table, startCity, endCity)));
					minPath.setVisible(true);
					minPathLabel.setVisible(true);
					minPathLabel.setText(citiesInPath(table, startCity, endCity));
//					String sff = findAllPathsPossible(toChoice, fromChoice);
//					minPathLabel.setText(sff);
//					String[] vvv = sff.split("\n");
//					minPathLabel.setText("pk");
//					for (int i = 0; i < vvv.length; i++) {
//					if (vvv[0] != null)
//						minPathLabel.setText(vvv[0]);
//					else
//						minPathLabel.setText("null");
////					}
					ViewAll.setVisible(true);
				}
			});
			TextArea tableTA = new TextArea();
			tableTA.setStyle("-fx-border-color: DARKGREEN;");
			VBox v1 = new VBox();
			Button back = new Button("Back");
			v1.getChildren().addAll(tableTA, back);
			v1.setAlignment(Pos.CENTER);
			// dp table scene
			viewTable.setOnAction(r -> {
				tableTA.setText(dpString(table));
				Scene scene = new Scene(v1, 400, 400);
				primaryStage.setScene(scene);
				primaryStage.setTitle("DP Table");
				primaryStage.show();
			});
			back.setOnAction(m -> {
//				scene = new Scene(v0, 400, 400);
//				scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
//				scene.setRoot(v0);
				primaryStage.setScene(scene);
			});
			TextArea SolutionsTA = new TextArea();
			Button back0 = new Button("Back");
			SolutionsTA.setStyle("-fx-border-color: DARKGREEN;");
			VBox v2 = new VBox();
			v2.getChildren().addAll(SolutionsTA, back0);
			v2.setAlignment(Pos.CENTER);
			// show all solution scene
			ViewAll.setOnAction(r -> {
				SolutionsTA.setText(findAllPathsPossible(fromChoice, toChoice));
				Scene scene = new Scene(v2, 400, 400);
				scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				primaryStage.setScene(scene);
				primaryStage.setTitle("Altarnative Solutions");
				primaryStage.show();
			});
			back0.setOnAction(v -> {
//				scene = new Scene(v0, 400, 400);
//				scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
//				scene.setRoot(v0);
				primaryStage.setScene(scene);
			});
			BorderPane p = new BorderPane();
			p.setCenter(v0);
			scene = new Scene(p, 400, 400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.setTitle("Minimum Cost Calculator");
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// returns the dp table
	public static int[][] readAndFill() {
		int numOfCities = 0;
		try {
			File file = new File("C:\\Users\\batoo\\Downloads\\proj1algo.txt");
			Scanner sc = new Scanner(file);
			String startandEnd = sc.nextLine();
			String[] sss = startandEnd.split(",");
			startCity = sss[0];
			endCity = sss[1];
			System.out.println(startCity + endCity);
//			numOfCities = Integer.parseInt(number);
			// Read the number of cities from the first line
			String number = sc.nextLine();
			numOfCities = Integer.parseInt(number);

			// Initialize the dp table
			int[][] table = new int[numOfCities][numOfCities];

			// Keep track of line number and city names
			int numOfLine = 0;
			String[] city = new String[numOfCities];
			String cityEnd = "";
			String input = "";

			while (sc.hasNext()) {
				numOfLine++;

				// Read the start and end cities from the second line
				if (numOfLine == 1) {
					String s = sc.nextLine();
					String[] str = s.split(", ");
					cityEnd = str[1];
					city[0] = str[0]; // start city
					city[numOfCities - 1] = str[1]; // end city
					continue;
				}

				String s = sc.nextLine();
				input += s + "\n";
				String[] str = s.split(", ");
				city[numOfLine - 2] = str[0];

				// Add cities to choice boxes
				start.getItems().addAll(str[0]);
				end.getItems().addAll(str[0]);
			}

			start.getItems().addAll(cityEnd);
			end.getItems().addAll(cityEnd);

			// Initialize the table with maximum integer value
			for (int i = 0; i < table.length; i++) {
				for (int j = 0; j < table[i].length; j++) {
					if (i == j) // the cost from moving from the city to itself is 0
						table[i][j] = 0;
					else // cannot move backward or in the same stage
						table[i][j] = Integer.MAX_VALUE;
				}
			}

			String[][] next = new String[numOfCities][numOfCities];
			// taking every line in the file
			String[] x = input.split("\n");
//			for (int i = 0; i < x.length; i++) {
//				System.out.println(x[i]);
//			}
			// processing input
			for (int i = 0; i < x.length; i++) {
				String[] parts = x[i].split(", (?=\\[)"); // the next stage cities are in the ,[,,] format
				int city1 = i;
				for (int j = 1; j < parts.length; j++) {
					String[] cityAndCosts = parts[j].replaceAll("[\\[\\]]", "").split(",");
					String item = cityAndCosts[0].trim();
					int city2 = 0;

					for (int k = 0; k < start.getItems().size(); k++) {
						if (start.getItems().get(k).equals(item)) {
							city2 = k; // location of the second city
							break;
						}
					}
					// getting total cost
					int petrolCost = Integer.parseInt(cityAndCosts[1].trim());
					int hotelCost = Integer.parseInt(cityAndCosts[2].trim());
					table[city1][city2] = petrolCost + hotelCost;
				}
			}

			// Read and extract strings from another file
			String[][] data = new String[numOfCities][];
			int dataIndex = 0;
			try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\batoo\\Downloads\\proj1.txt"))) {
				String line;
				while ((line = reader.readLine()) != null) {
					String[] lineData = line.split(",");
					String[] extractedStrings = new String[lineData.length];
					int index = 0;
					for (String element : lineData) {
						element = element.split(",")[0].trim().replaceAll("[\\[\\]]", "");
						if (!isNumeric(element)) {
							extractedStrings[index] = element;
							index++;
						}
					}
					data[dataIndex++] = Arrays.copyOf(extractedStrings, index);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}

			// Process data and update the table
			for (int i = 0; i < numOfCities; i++) {
				for (int j = 0; j < numOfCities; j++) {
					for (int k = 0; k < numOfCities; k++) {
						if (table[j][i] == Integer.MAX_VALUE || table[i][k] == Integer.MAX_VALUE)
							continue;
						if (i == 0) {
							int w = table[j][i] + table[i][k];
						} else if (table[j][k] > table[j][i] + table[i][k]) {
							table[j][k] = table[j][i] + table[i][k];
						}
					}
				}
			}

			System.out.println("Done reading the file");
			return table;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// returns if the string given can be parsed into double
	private static boolean isNumeric(String element) {
		try {
			Double.parseDouble(element);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	// returns the dp table as a string so it can be shown into a text area
	private static String dpString(int[][] table) {
		StringBuilder sb = new StringBuilder();
		sb.append("                 "); // so that horizontal start is not above the vertical start
		String[] cities = { "Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End" };
		// appending cities frame
		for (String city : cities) {
			sb.append(String.format("%-15s", city));
		}
		sb.append("\n");
		// appending table values
		for (int i = 0; i < table.length; i++) {
			sb.append(String.format("%-15s", cities[i]));
			for (int j = 0; j < table[i].length; j++) {
				if (table[i][j] == Integer.MAX_VALUE) {
					sb.append(String.format("%-15s", "x"));
				} else {
					sb.append(String.format("%-15d", table[i][j]));
				}
			}
			sb.append("\n");
		}

		return sb.toString();
	}

	// given array of city, find the index of the given string
	private static int getIndex(String[] citys, String city) {
		for (int i = 0; i < citys.length; i++) {
			if (citys[i].equals(city))
				return i;
		}
		return -1; // not found
	}

	/*
	 * get the index of the start city and the end city, so the minimum cost will be
	 * in that indexes in the table
	 */
	private static int minCost(int[][] table, String from, String to) {
		String[] c = { "Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End" };
		int fromIndex = getIndex(c, from);
		int toIndex = getIndex(c, to);
		return table[fromIndex][toIndex];
	}

	// returns the minimum cost path
	public static String citiesInPath(int[][] dpTable, String startCity, String endCity) {
		String[] cities = { "Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End" };
		StringBuilder sb = new StringBuilder();
		int startCityIndex = getIndex(cities, startCity); // start index
		int endCityIndex = getIndex(cities, endCity); // end index
		int currentCityIndex = startCityIndex; // moving from the start city initially

		if (currentCityIndex != -1) {
			sb.append(cities[currentCityIndex]).append("--->");
			while (currentCityIndex != endCityIndex && currentCityIndex != -1) { // still didn't reach the end city
				int nextCityIndex = -1;
				int minCost = Integer.MAX_VALUE;
				for (int i = 0; i < dpTable.length; i++) {
					if (i != currentCityIndex && dpTable[currentCityIndex][i] != Integer.MAX_VALUE) {// still can move
																										// into the
																										// going_to city
						if (dpTable[currentCityIndex][i] < minCost) { // found the minimum cost
							minCost = dpTable[currentCityIndex][i];
							nextCityIndex = i;
						}
					}
				}
				if (nextCityIndex != -1) { // still can move
					currentCityIndex = nextCityIndex;
					sb.append(cities[currentCityIndex]);
					if (currentCityIndex != endCityIndex) {
						sb.append(" -> ");
					}
				} else {
					break;
				}
			}
		}
		return sb.toString();
	}

	// returns all alternative solutions
	private static String findAllPathsPossible(String start, String end) {
		StringBuilder sb = new StringBuilder();
////	    sb.append(start).append("-->");
//		// node class have the city and its stage
		Node[] cities = { new Node("Start", 0), new Node("A", 1), new Node("B", 1), new Node("C", 1), new Node("D", 2),
				new Node("E", 2), new Node("F", 3), new Node("G", 3), new Node("H", 3), new Node("I", 3),
				new Node("J", 4), new Node("K", 4), new Node("L", 4), new Node("End", 5) };
		Node startNode = getNodeByName(start, cities);
		// finding all possible paths from the point i am in
		findAllPaths(startNode, end, sb, new String[cities.length], 0);

		return sb.toString();
	}

	// recursive to find the rest of the path
	private static void findAllPaths(Node current, String end, StringBuilder sb, String[] visitedCities, int length) {
		Node[] cities = { new Node("Start", 0), new Node("A", 1), new Node("B", 1), new Node("C", 1), new Node("D", 2),
				new Node("E", 2), new Node("F", 3), new Node("G", 3), new Node("H", 3), new Node("I", 3),
				new Node("J", 4), new Node("K", 4), new Node("L", 4), new Node("End", 5), };
		if (current != null)
			visitedCities[length] = current.getName();
		length++; // length of path
		if (current.getName().equals(end)) {
			// Found the end city append the path to StringBuilder
			for (int i = 0; i < length; i++) {
				sb.append(visitedCities[i]).append("-->");
			}
			sb.append("\n");
		} else {
			// Continue exploring paths from current node
			String[] nextCities = nextStageCities(current.getStage(), cities);
			for (String nextCity : nextCities) {
				if (nextCity != null && !contains(visitedCities, nextCity, length)) { // still have cities to move on to
																						// them
					Node nextNode = getNodeByName(nextCity, cities);
					findAllPaths(nextNode, end, sb, visitedCities, length);
				}
			}
		}
	}

	private static boolean contains(String[] array, String city, int length) {
		for (int i = 0; i < length; i++) {
			if (array[i].equals(city)) {
				return true;
			}
		}
		return false;
	}

	// node does include the city name and stage
	private static Node getNodeByName(String name, Node[] cities) {
		for (Node city : cities) {
			if (city.getName().equals(name)) {
				return city;
			}
		}
		return null;
	}

	// returns array of the cities in the next stage of the given stage
	private static String[] nextStageCities(int stage, Node[] cities) {
		String[] nextStage = new String[4];
		int s = 0; // for the length of the nextStage array
		for (int i = 0; i < cities.length; i++) {
			if (cities[i].getStage() == stage + 1) {
				nextStage[s] = cities[i].getName();
				if (s < nextStage.length)
					s++;
				else
					break;
			}
		}

		return nextStage;
	}

	public static void main(String[] args) throws FileNotFoundException {
//		Node[] cities = { new Node("Start", 0), new Node("A", 1), new Node("B", 1), new Node("C", 1), new Node("D", 2),
//				new Node("E", 2), new Node("F", 3), new Node("G", 3), new Node("H", 3), new Node("I", 3),
//				new Node("J", 4), new Node("K", 4), new Node("L", 4), new Node("End", 5), };
//		System.out.println(findAllPathsPossible("A", "End"));
//		String[] s = nextStageCities(0, cities);
//		for (int i = 0; i < s.length; i++) {
//			System.out.println(s[i]);
//		}
//		int[][] n = readAndFill();
//		for (int i = 0; i <n.length; i++) {
//			System.out.println(n[i]);
//		}
//		String path = citiesInPath(n, "A", "L");
//		System.out.println("Path: " + path);
//		String[] c = { "Start", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "End" };
//		System.out.println(citiesInPath(n,  "A", "End"));
//		System.out.println(minCostPath(n, "A", "L"));
//		System.out.println(dpString(n));
		launch(args);
//		for (int i = 0; i < n.length; i++) {
//			for (int j = 0; j < n[i].length; j++) {
//				System.out.print(n[i][j] + "\t");
//			}
//			System.out.println();
//		}
	}

}
