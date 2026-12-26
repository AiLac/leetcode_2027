import java.util.HashSet;
import java.util.Set;

public class _128_最长连续序列 {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }

        Set<Integer> numsSet = new HashSet<>();

        for(int num: nums) {
            numsSet.add(num);
        }

        int maxLength = 0;
        for(Integer num: numsSet) {

            if (numsSet.contains(num - 1)) {
                continue;
            }

            int length = 1;
            while(numsSet.contains(++num)) {
                length++;
            }

            maxLength = Math.max(maxLength, length);
        }
        return maxLength;
    }
}
