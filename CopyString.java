public class CopyString {
    public static void main(String[] args) {
        String str1 = "Java Programming";
        char[] source = str1.toCharArray();
        char[] dest = new char[source.length];

        for (int i = 0; i < source.length; i++) {
            dest[i] = source[i];
        }

        String str2 = new String(dest);
        System.out.println("Copied string: " + str2);
    }
}

