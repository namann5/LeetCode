class Solution {
    public String maximumOddBinaryNumber(String s) {

        int ones = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }

        StringBuilder sb = new StringBuilder();

        // Put ones at the beginning (except one)
        for (int i = 0; i < ones - 1; i++) {
            sb.append('1');
        }

        // Put zeros in the middle
        for (int i = 0; i < s.length() - ones; i++) {
            sb.append('0');
        }

        // Last digit must be 1
        sb.append('1');

        return sb.toString();
    }
}