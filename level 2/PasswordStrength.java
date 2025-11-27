import java.util.*;

public class PasswordStrength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String p = sc.nextLine();

        boolean u = p.matches(".*[A-Z].*");
        boolean l = p.matches(".*[a-z].*");
        boolean d = p.matches(".*[0-9].*");
        boolean s = p.matches(".*[^A-Za-z0-9].*");

        if (p.length() >= 8 && u && l && d && s)
            System.out.println("Strong");
        else
            System.out.println("Weak");
    }
}
