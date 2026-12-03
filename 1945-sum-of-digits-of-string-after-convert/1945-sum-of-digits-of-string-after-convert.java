
class Solution {
    public int getLucky(String s, int k) {
        String num = "";

        for (int i = 0; i < s.length(); i++) {
            num += (s.charAt(i) - 'a' + 1);
        }

        int sum = 0;

        for (int j = 0; j < k; j++) {
            sum = 0;

            for (int i = 0; i < num.length(); i++) {
                sum += num.charAt(i) - '0';
            }

            num = String.valueOf(sum);
        }

        return sum;
    }
}
