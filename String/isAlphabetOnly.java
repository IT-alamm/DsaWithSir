public class isAlphabetOnly {

    public static boolean isAlphabetContain(String str) {

        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String replaceWith(String str, char ch) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                sb.append(ch);
            } else {
                sb.append(str.charAt(i));
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "alsm ";
        System.out.println(isAlphabetContain(str));

        System.out.println(replaceWith(str, 'a'));

    }
}
