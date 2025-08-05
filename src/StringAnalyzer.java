public class StringAnalyzer {

    public static String reverseSentence(String sentence) {
        StringBuilder sb = new StringBuilder(sentence);
        return sb.reverse().toString();
    }

    public static void printStringComparison() {
        String s1 = "HDFC";
        String s2 = "hdfc";
        System.out.println("String Comparison: HDFC equals hdfc → " + s1.equals(s2));
        System.out.println("String Comparison: HDFC compareTo HDFC → " + s1.compareTo("HDFC"));
    }
}
