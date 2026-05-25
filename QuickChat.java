import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
 
/**
 * QuickChat — Main application entry point.
 *
 * Part 2: Sending Messages
 * Covers: loops, string manipulation, OOP, unit testing.
 */
public class QuickChat {
 
    // ---------------------------------------------------------------
    // In-memory message store
    // ---------------------------------------------------------------
    private static final List<Message> sentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;
 
    // ---------------------------------------------------------------
    // Main
    // ---------------------------------------------------------------
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // --- Login gate (from Part 1) ---
        if (!login(scanner)) {
            System.out.println("Login failed. Exiting QuickChat.");
            scanner.close();
            return;
        }
 
        // --- Welcome & menu loop ---
        System.out.println("\nWelcome to QuickChat.");
 
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();
 
            switch (input) {
                case "1":
                    sendMessagesFlow(scanner);
                    break;
                case "2":
                    System.out.println("Coming Soon.");
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye! Thank you for using QuickChat.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
 
        scanner.close();
    }
 
    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n========== QuickChat Menu ==========");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.println("====================================");
    }
 
    // ---------------------------------------------------------------
    // Simple login (reused from Part 1 logic)
    // ---------------------------------------------------------------
    private static boolean login(Scanner scanner) {
        System.out.println("===== QuickChat Login =====");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
 
        // Simplified check — Part 1 would validate against stored credentials.
        // For Part 2 purposes we accept any non-empty username/password.
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Username or password cannot be empty.");
            return false;
        }
        System.out.println("Login successful! Welcome, " + username + ".");
        return true;
    }
 
    // ---------------------------------------------------------------
    // Send Messages flow
    // ---------------------------------------------------------------
    private static void sendMessagesFlow(Scanner scanner) {
 
        // Step 5 — user defines how many messages to send
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages would you like to send? ");
            try {
                numMessages = Integer.parseInt(scanner.nextLine().trim());
                if (numMessages <= 0) System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
 
        // Message loop
        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
            Message msg = new Message(i);
 
            // 1. Validate Message ID (auto-generated)
            if (!msg.checkMessageID()) {
                System.out.println("ERROR: Message ID generation failed.");
                continue;
            }
 
            // 2. Get & validate recipient
            String recipientResult = "";
            while (!recipientResult.equals("Cell phone number successfully captured.")) {
                System.out.print("Enter recipient cell number (with international code e.g. +27...): ");
                String cell = scanner.nextLine().trim();
                recipientResult = msg.checkRecipientCell(cell);
                System.out.println(recipientResult);
            }
 
            // 3. Get & validate message text
            String msgResult = "";
            while (!msgResult.equals("Message ready to send.")) {
                System.out.print("Enter message (max 250 characters): ");
                String text = scanner.nextLine();
                msgResult = msg.setMessageText(text);
                System.out.println(msgResult);
            }
 
            // 4. Generate hash
            String hash = msg.createMessageHash();
            System.out.println("Message Hash: " + hash);
 
            // 5. Send / disregard / store
            String sendResult = msg.sentMessage(scanner);
            System.out.println(sendResult);
 
            // 6. If sent, record it
            if ("Sent".equals(msg.getStatus())) {
                sentMessages.add(msg);
                totalMessagesSent++;
                System.out.println("\n" + msg.printMessages());
 
                // Optionally save to JSON
                MessageStorage.storeMessage(msg);
            } else if ("Stored".equals(msg.getStatus())) {
                sentMessages.add(msg);
                MessageStorage.storeMessage(msg);
            }
            // Disregarded messages are not added to the list
        }
 
        // Step 8 — display total after all messages
        System.out.println("\n========================================");
        System.out.println("Total messages sent: " + returnTotalMessages());
        System.out.println("========================================");
    }
 
    // ---------------------------------------------------------------
    // returnTotalMessages — returns total number of messages sent
    // ---------------------------------------------------------------
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
 
    // ---------------------------------------------------------------
    // printAllMessages — returns all messages sent while running
    // ---------------------------------------------------------------
    public static String printAllMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append(m.printMessages()).append("\n");
        }
        return sb.toString();
    }

    private static class Message {

        public Message() {
        }

        private Message(int i) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private boolean checkMessageID() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private AbstractStringBuilder printMessages() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private Object getStatus() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String sentMessage(Scanner scanner) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String createMessageHash() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String setMessageText(String text) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String checkRecipientCell(String cell) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

    private static class AbstractStringBuilder {

        public AbstractStringBuilder() {
        }
    }
}