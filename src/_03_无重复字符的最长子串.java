import java.io.IOException;
import java.util.Scanner;

public class _03_无重复字符的最长子串 {
    // 3.无重复字符的最长子串
    // https://leetcode.cn/problems/longest-substring-without-repeating-characters/description/

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            System.out.println(lengthOfLongestSubstring(input));
        }
    }

    public static int lengthOfLongestSubstring(String s) {
        // 滑动窗口
        int end = 0;
        int maxLength = 0;
        StringBuilder substring = new StringBuilder();

        while (end <= s.length() - 1) {
            int repeatIndex = substring.toString().indexOf(s.charAt(end));
            if (repeatIndex >= 0) {
                substring = new StringBuilder(substring.substring(repeatIndex + 1));
            }
            substring.append(s.charAt(end++));
            maxLength = Math.max(substring.length(), maxLength);
        }
        return maxLength;
    }
}
