public class Task8 {
    public static void main(String[] args) {
        String[] tests = {
            "The user with the nickname koala757677 this month wrote 3 times more comments than the user with the nickname croco181dile920 4 months ago",
            "1 22 333 abc a1",
            "hello world",
            "",
            "hello, world",
            null
        };
        for (String t : tests) {
            try {
                System.out.println(countNumbers(t));
            } catch (IllegalArgumentException | NullPointerException e) {
                System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    static int countNumbers(String s) {
        if (s == null) {
            throw new NullPointerException("String is null");
        }
        int count = 0;
        for (String word : s.split(" ")) {
            if (word.isEmpty()) {
                continue;
            }
            boolean onlyDigits = true;
            for (char c : word.toCharArray()) {
                boolean digit = c >= '0' && c <= '9';
                boolean letter = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
                if (!digit && !letter) {
                    throw new IllegalArgumentException("Invalid character: " + c);
                }
                if (!digit) {
                    onlyDigits = false;
                }
            }
            if (onlyDigits) {
                count++;
            }
        }
        return count;
    }
}
