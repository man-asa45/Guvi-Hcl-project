import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {
        // Suppress MongoDB driver logs
        Logger mongoLogger = Logger.getLogger("org.mongodb.driver");
        mongoLogger.setLevel(Level.SEVERE);  // Show only SEVERE errors

        // Start your Assignment Tracker UI
        AssignmentPortalUI.main(args);
    }
}
