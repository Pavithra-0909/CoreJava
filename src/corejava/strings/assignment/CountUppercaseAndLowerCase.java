package corejava.strings.assignment;

public class CountUppercaseAndLowerCase {

    public static void main(String[] args) {
        String str = "PaviThra";
        
        String upper = "";
        String lower = "";
        int uCount = 0, lCount = 0;
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                if (!upper.isEmpty()) {
                    upper = upper + ",";
                }

                upper = upper + ch;
                uCount++;
            }
            else if (ch >= 'a' && ch <= 'z') {

                if (!lower.isEmpty()) {
                    lower = lower + ",";
                }

                lower = lower + ch;
                lCount++;
            }
        }

        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Uppercase count: " + uCount);
        System.out.println("Lowercase count: " + lCount);
    }
}
