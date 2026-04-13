@SuppressWarnings("unused")
public class StringTasks {
    /**
     * Проверьте, что строка состоит только из строчных букв
     * */
    public static boolean isLowerCase(String input) {
        if (input == null || input.isEmpty()) return false;
        for (char c : input.toCharArray()) {
            if (!Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Проверьте, что строка состоит только из заглавных букв
     * */
    public static boolean isUpperCase(String input) {
        if (input == null || input.isEmpty()) return false;
        for (char c : input.toCharArray()) {
            if (!Character.isUpperCase(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Строка начинается с заглавной буквы, а все остальные строчные
     * */
    public static boolean isCapitalized(String input) {
        if (input == null || input.isEmpty()) return false;
        if (!Character.isUpperCase(input.charAt(0))) return false;
        for (int i = 1; i < input.length(); i++) {
            if (!Character.isLowerCase(input.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Проверьте, что в строке чередуются буквы, т.е. первая заглавная, вторая строчная,
     * третья заглавная и т.д. Или наоборот, первая строчная, вторая заглавная, третья строчная и т.д.
     * Используйте конструкцию Character.isUpperCase(‘z’), чтобы определить, верно ли, что символ является заглавной
     * буквой. (аналогично Character.isLowerCase())
     * */
    public static boolean isMixedCase(String input) {
        if (input == null || input.isEmpty()) return false;
        boolean expectedUpper = Character.isUpperCase(input.charAt(0));
        if (!expectedUpper && !Character.isLowerCase(input.charAt(0))) return false;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (expectedUpper) {
                if (!Character.isUpperCase(c)) return false;
            } else {
                if (!Character.isLowerCase(c)) return false;
            }
            expectedUpper = !expectedUpper;
        }
        return true;
    }

    /**
     * Дана строка, проверьте, является ли она палиндромом. Т.е. верно ли, что если ее
     * прочитать с конца в начало, то получится та же строка. Вне алфавитные символы игнорируйте.
     * */
    public static boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) return false;
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        String clean = sb.toString();
        if (clean.isEmpty()) return false;
        int len = clean.length();
        for (int i = 0; i < len / 2; i++) {
            if (clean.charAt(i) != clean.charAt(len - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    /**
     *  Аналогично функции палиндрома, но функция имеет второй логический параметр
     * strict, если он false, то при проверке нужно учитывать только порядок букв, а не регистр или прочие знаки.
     * */
    public static boolean isStrictPalindrome(String input, boolean isStrict) {
        if (input == null || input.isEmpty()) return false;
        if (!isStrict) {
            return isPalindrome(input);
        }
        int len = input.length();
        for (int i = 0; i < len / 2; i++) {
            if (input.charAt(i) != input.charAt(len - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    /**
     *  Надо реализовать метод, который принимает на вход String,
     *  удаляет рядом стоящие парные буквы и возвращает остаток.
     *  Примеры ожидаемого поведения программы:
     *  "aab" -> "b", "aabb" -> "", "abfbaf" -> "abfbaf”, "abccbaf" -> "f"
     *  Решение должно иметь вычислительную сложность O(n).
     */
    public static String pairLetters(String input) {
        if (input == null) return null;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == c) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

}
