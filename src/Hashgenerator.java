import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

public class HashGenerator {

    public static String hashSHA256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : encodedHash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }
    
    public static void main(String[] args) {
        // Step 1: Input Dialog
        String userInput = JOptionPane.showInputDialog(null, 
            "Enter a string to hash (SHA-256):", 
            "Hash Generator", 
            JOptionPane.QUESTION_MESSAGE);
        
        // Exit if user cancels
        if (userInput == null || userInput.isEmpty()) return;
        
        // Step 2: Generate Hash
        String hash = hashSHA256(userInput);
        
        if (hash != null) {
            // Step 3: Use a JTextArea for the result
            // This allows the user to easily highlight and copy the hash
            JTextArea textArea = new JTextArea(hash);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(400, 100));

            JOptionPane.showMessageDialog(null, scrollPane, "SHA-256 Hash Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error: Algorithm not found.", "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}