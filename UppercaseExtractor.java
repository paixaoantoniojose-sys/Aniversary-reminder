public class UppercaseExtractor {

    public static String getEveryNthUppercase(String text, int n) {
        if (text == null || n <= 0) return "";

        StringBuilder uppercase = new StringBuilder();

        text.chars()
                .filter(Character::isUpperCase)
                .forEach(c -> uppercase.append((char) c));

        StringBuilder result = new StringBuilder();
        for (int i = n - 1; i < uppercase.length(); i += n) {
            result.append(uppercase.charAt(i));
        }

        return result.toString();
    }
}
