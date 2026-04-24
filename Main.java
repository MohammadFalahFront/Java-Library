public class Main {
    public static void main(String[] args) {
        // Create the table once (optional)
        Database.createTable();

            new MainMenu().setVisible(true);
    }
}

/*
javac -cp ".;sqlite-jdbc.jar" *.java
java -cp ".;sqlite-jdbc.jar" Main
 */