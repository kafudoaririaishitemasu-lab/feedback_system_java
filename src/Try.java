public class Try {
        public static boolean containsOnlySpaces(String str) {
            // Remove leading and trailing whitespace
            String trimmedStr = str.trim();
            // Check if the trimmed string is empty
            return trimmedStr.isEmpty();
        }

    public static void main(String[] args) {
        String name = "ayush kumar";
        String trimmedStr = name.trim();
        System.out.println(name.equals("ayush kumar"));

    }
}
