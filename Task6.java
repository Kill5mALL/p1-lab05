public class Task6 {
    public static void main(String[] args) {
        String[] tests = {"777", "0", "17", "1234", "-777", "", "128", "7a", null};
        for (String t : tests) {
            try {
                System.out.println(t + " -> " + octStringToInt(t));
            } catch (IllegalArgumentException | NullPointerException e) {
                System.out.println(t + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    static int octStringToInt(String s) {
        if (s == null) {
            throw new NullPointerException("String is null");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("String is empty");
        }
        int result = 0;
        for (char c : s.toCharArray()) {
            if (c < '0' || c > '7') {
                throw new IllegalArgumentException("Not an octal digit: " + c);
            }
            if (result > (Integer.MAX_VALUE - (c - '0')) / 8) {
                throw new IllegalArgumentException("Number is too big for int ;( ");
            }
            result = result * 8 + (c - '0');
        }
        return result;
    }
}
