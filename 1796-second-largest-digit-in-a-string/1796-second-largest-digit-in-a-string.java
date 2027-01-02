class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = -1;
        for (char ch : s.toCharArray()) {
            int digit = ch - '0';
            if (Character.isDigit(ch) && digit > largest) {

                secondLargest = largest;
                largest = digit;

            } else if(digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }
        return secondLargest == Integer.MIN_VALUE ? -1 : secondLargest;
    }
}