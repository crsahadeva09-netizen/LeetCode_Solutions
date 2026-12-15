class Solution {
    public String[] findWords(String[] words) {
        char[] arr1 = "qwertyuiop".toCharArray();
        char[] arr2 = "asdfghjkl".toCharArray();
        char[] arr3 = "zxcvbnm".toCharArray();
        List<String> ans = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String str = words[i];
            int row = -1;
            boolean valid = true;

            for (int k = 0; k < str.length(); k++) {
                char ch = Character.toLowerCase(str.charAt(k));
                int curRow = findRow(ch, arr1, arr2, arr3);

                if (curRow == -1) {
                    valid = false;
                    break;
                }
                if (row == -1) {
                    row = curRow;
                } else if (row != curRow) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans.add(str);
            }
        }

        return ans.toArray(new String[0]);
    }

    private int findRow(char ch, char[] arr1, char[] arr2, char[] arr3) {
        for (int j = 0; j < arr1.length; j++) {
            if (ch == arr1[j]) return 1;
        }
        for (int j = 0; j < arr2.length; j++) {
            if (ch == arr2[j]) return 2;
        }
        for (int j = 0; j < arr3.length; j++) {
            if (ch == arr3[j]) return 3;
        }
        return -1;
    }
}