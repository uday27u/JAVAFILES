public class stringvowels {
    public static void main(String[] args) {

        String arr[] = {"apple", "banana", "orange"};

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length(); j++) {

                char ch = arr[i].charAt(j);

                if (ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' ||
                    ch == 'u') {

                    count++;
                }
            }
        }

        System.out.println("Total number of vowels = " + count);
    }
}
