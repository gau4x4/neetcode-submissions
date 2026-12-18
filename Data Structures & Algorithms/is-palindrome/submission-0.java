class Solution {
    private boolean isAlphabet(char c) {
        if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
            return true;
        }
        return false;
    }

    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            boolean isLeftChar = isAlphabet(leftChar);
            boolean isRightChar = isAlphabet(rightChar);

            if (isLeftChar && isRightChar) {
                if (leftChar != rightChar)
                    return false;
                left++;
                right--;
            } else if (!isLeftChar)
                left++;
            else if (!isRightChar)
                right--;
        }
        return true;
    }

}