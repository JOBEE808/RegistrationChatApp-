
 
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
 
/**
 * Handles storing messages to a JSON file.
 * Research component — stores message data in JSON format.
 */

public class MessageStorage {
 
    private static final String FILE_PATH = "stored_messages.json";
    /**
     * Stores a single message to the JSON file (appends to array).
     * @param message the message to store
     */
 
    /**
     * Stores all messages in a single JSON array to the file.
     * @param messages list of messages to store
     */
    public static void storeAllMessages(List<Message> messages) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < messages.size(); i++) {
            sb.append(buildJson(messages.get(i)));
            if (i < messages.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
 
        try (FileWriter fw = new FileWriter(FILE_PATH)) {
            fw.write(sb.toString());
            System.out.println("All messages saved to " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }
 
    private static String buildJson(Message m) {
        return "  {\n"
                + "    \"messageID\": \"" + m.getMessageID() + "\",\n"
                + "    \"messageNumber\": " + m.getMessageNumber() + ",\n"
                + "    \"recipient\": \"" + safe(m.getRecipient()) + "\",\n"
                + "    \"messageText\": \"" + safe(m.getMessageText()) + "\",\n"
                + "    \"messageHash\": \"" + safe(m.getMessageHash()) + "\",\n"
                + "    \"status\": \"" + safe(m.getStatus()) + "\"\n"
                + "  }";
    }
 
    private static String safe(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }

    /**
     *
     * @param msg
     */
     private static void storeMessage(Message msg) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    private static class Message {

        public Message() {
        }

        private String getMessageID() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getMessageNumber() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getRecipient() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getMessageHash() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getMessageText() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getStatus() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}