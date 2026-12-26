import java.util.*;
import java.util.stream.Stream;

public class _01_两数之和 {
    // https://leetcode.cn/problems/two-sum/solutions/434597/liang-shu-zhi-he-by-leetcode-solution/
    // 学习更优秀解法

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        int target = scanner.nextInt();

        List<Integer> nums = Stream.of(input.split(" ")).map(Integer::valueOf).toList();
        List<Integer> answer = solve(nums, target);
        System.out.println(answer.get(0) + " " + answer.get(1));
    }

    private static List<Integer> solve(List<Integer> nums, int target) {
        Map<Integer, List<Integer>> indexs = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            int num = nums.get(i);
            if (indexs.containsKey(num)) {
                indexs.get(num).add(i);
            } else {
                List<Integer> indexList = new ArrayList<>();
                indexList.add(i);
                indexs.put(num, indexList);
            }
        }

        // 判断求和值
        for (int i = 0; i < nums.size(); i++) {
            int num = nums.get(i);
            if (num * 2 > target) {
                continue;
            }
            if (num * 2 == target) {
                if (indexs.get(num).size() >= 2) {
                    return List.of(indexs.get(num).getFirst(), indexs.get(num).get(1));
                }
                continue;
            }
            if (indexs.containsKey(target - num)) {
                return List.of(i, indexs.get(target - num).getFirst());
            }
        }
        return new ArrayList<>();
    }
}
