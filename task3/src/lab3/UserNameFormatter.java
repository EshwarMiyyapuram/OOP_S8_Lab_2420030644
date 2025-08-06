package lab3;
public class UserNameFormatter {
    public static void main(String[] args) {
        String name = "  rAjEsh ";
        name = name.trim();               // Removes leading/trailing spaces
        name = name.toLowerCase();        // Converts to lowercase
        name = name.replace("a", "@");    // Replaces 'a' with '@'
        System.out.println("Formatted Name: " + name);
    }
}