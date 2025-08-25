package Task1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {

    public static boolean NameValidation(String name) {
        String regex1 = "^[A-Z]{1}[a-zA-Z ]{1,25}$";
        return (name.matches(regex1));
    }

    public static boolean EmailValidation(String email) {
        String regex2 = "^([a-z0-9._%+-]+)@([a-zA-Z0-9.-]+)\\.(com|co\\.in|org)$";

        Pattern pattern = Pattern.compile(regex2);
        Matcher matcher = pattern.matcher(email);

        if (matcher.matches()) {
            String local = matcher.group(1);
            String domain = matcher.group(2);

            return !local.equalsIgnoreCase(domain);
        } else {
            return false;
        }
    }

    public static boolean ContactValidation(String contact) {
        String regex3 = "^(\\+91)?\\d{10}$";
        return (contact.matches(regex3));
    }

    public static boolean ProductNameValidation(String name) {
        String regex4 = "^[a-z]{1,25}$";
        return (name.matches(regex4));
    }

}
