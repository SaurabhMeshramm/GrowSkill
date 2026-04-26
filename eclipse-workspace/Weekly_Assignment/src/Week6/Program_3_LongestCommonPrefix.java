package Week6;

public class Program_3_LongestCommonPrefix {

	public static void main(String[] args) {
		String[] strs = {"flower", "flow", "flight"};

        String first = strs[0];
        String result = "";

        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    System.out.println(result);
                    return;
                }
            }

            result += ch; // build prefix
        }

        System.out.println(result);
	}
}
