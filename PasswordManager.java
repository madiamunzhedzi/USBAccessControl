/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usbaccesscontrol;
import javax.swing.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
/**
 *
 * @author Orifuna
 */
public class PasswordManager {
    private static final Path FILE =
            Paths.get(System.getProperty("user.home"), ".usbctrl.pass");

    public static boolean isPasswordSet() {
        return Files.exists(FILE);
    }
    public static void setPassword(String raw) throws Exception {
        Files.writeString(FILE, hash(raw));
    }
    
    public static boolean check(String raw) throws Exception {
        if (!isPasswordSet()) return true;
        String stored = Files.readString(FILE);
        return stored.equals(hash(raw));
    }

    private static String hash(String s) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(s.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }
    
    public static boolean ask(JFrame parent) {
        try {
            if (!isPasswordSet()) {
                String pw = JOptionPane.showInputDialog(
                        parent, "Set new admin password:");
                if (pw != null && !pw.isEmpty()) {
                    setPassword(pw);
                    return true;
                } else {
                    return false;
                }
            }

            String pw = JOptionPane.showInputDialog(
                    parent, "Enter admin password:");
            return pw != null && check(pw);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent, "Error: " + ex.getMessage());
            return false;
        }
    }
}
