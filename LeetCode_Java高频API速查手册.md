<a id="top"></a>

# LeetCode 刷题 · Java 高频 API 速查手册

**查写法**　按题目要你做的操作找下面一行。**查报错**　直接跳到[报错与反例](#debug)。

**版本**　工程用 JDK 21。代码块只用 Java 8 已有的 API，较新写法另标版本。默认导入 `import java.util.*;`，流式收集另加 `import java.util.stream.Collectors;`。

| 我想做什么 | 先写这一句 | 继续查 |
|---|---|---|
| 把整数列表交回 `int[]` | `list.stream().mapToInt(Integer::intValue).toArray()` | [01 类型转换](#convert) |
| 把区间列表交回 `int[][]` | `rows.toArray(new int[0][])` | [01 二维数组](#convert) |
| 数组填初值、切片、判等 | `Arrays.fill(dp, -1)` · `Arrays.copyOfRange(a, l, r)` | [02 数组](#arrays) |
| 截取字符串、统计字母 | `s.substring(l, r)` · `cnt[s.charAt(i) - 'a']++` | [03 字符串与滑窗](#strings) |
| 撤销选择、保存路径 | `path.remove(path.size() - 1)` · `ans.add(new ArrayList<>(path))` | [04 列表与回溯](#list) |
| 计数、记下标、按键分组 | `freq.merge(x, 1, Integer::sum)` · `first.putIfAbsent(x, i)` | [05 哈希表与集合](#hash) |
| 按左端点排序 | `Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]))` | [06 排序与合并区间](#sort) |
| 求第 k 大 | `PriorityQueue<Integer> heap = new PriorityQueue<>();` | [07 堆与 Top K](#heap) |
| 栈、队列、双端队列 | `Deque<Integer> dq = new ArrayDeque<>();` | [08 栈与队列](#deque) |
| 找第一个 ≥ x、最后一个 ≤ x | 静态有序数组用二分，动态有序集合用 `ceiling`、`floor` | [09 有序查找](#search) |
| 分层遍历、建图、比较节点 | `int size = q.size();` · `graph.get(u).add(v)` · `slow == fast` | [10 链表、树与图](#graph) |
| 防溢出、取模、查二进制位 | `1L * a * b` · `Math.floorMod(x, m)` · `Integer.bitCount(x)` | [11 数值与位运算](#math) |
| 在 IDEA 中读输入、看结果 | `sc.nextInt()` · `Arrays.deepToString(matrix)` | [12 本地调试](#io) |

**长度看类型**　数组 `a.length`　·　字符串 `s.length()`　·　集合和 Map `c.size()`。

**区间看右端**　`[l, r)` 长 `r - l`，`[l, r]` 长 `r - l + 1`。下文 `n` 指输入规模，`k`、`m` 按所在例子取值。

<a id="convert"></a>

## 01　数组与集合互转

先看题目要求的返回类型。**一行整数**从 `List<Integer>` 拆箱到 `int[]`。**多行区间**从 `List<int[]>` 组装成 `int[][]`，每一行已经是一个数组对象。

| 已有 | 想得到 | 可直接使用的表达式 |
|---|---|---|
| `int[] a` | `Integer[]` | `Arrays.stream(a).boxed().toArray(Integer[]::new)` |
| `int[] a` | 可增删的 `ArrayList<Integer>` | `Arrays.stream(a).boxed().collect(Collectors.toCollection(ArrayList::new))` |
| `Integer[] b` | 可增删的 `List<Integer>` | `new ArrayList<>(Arrays.asList(b))` |
| `Integer[] b` | `int[]` | `Arrays.stream(b).mapToInt(Integer::intValue).toArray()` |
| `List<Integer> list` | `int[]` | `list.stream().mapToInt(Integer::intValue).toArray()` |
| `List<Integer> list` | `Integer[]` | `list.toArray(new Integer[0])` |
| `List<int[]> rows` | `int[][]` | `rows.toArray(new int[0][])` |
| `int[][] matrix` | `List<int[]>` | `new ArrayList<>(Arrays.asList(matrix))` |
| `String s` / `char[] chars` | `char[]` / `String` | `s.toCharArray()` / `new String(chars)` |

**第 215 题 · 用循环双向转换。** 转换时间和结果空间都是 O(n)。拆箱前要保证没有 `null`。如果只求第 k 大，可以直接遍历原数组[维护小顶堆](#heap)，省去数组转换。

```java
static List<Integer> toList(int[] nums) {
    List<Integer> list = new ArrayList<>(nums.length);
    for (int x : nums) list.add(x);
    return list;
}

static int[] toInts(List<Integer> list) {
    int[] ans = new int[list.size()];
    int i = 0;
    for (int x : list) ans[i++] = x;
    return ans;
}
```

**第 56 题 · 为什么 `new int[0][]` 能用？** `toArray(T[] a)` 接受引用类型元素。`List<int[]>` 的每个元素是 `int[]`，再套一层就得到 `int[][]`。传入的零长度数组提供目标类型，容量不够时方法会分配新数组。这里只复制行引用，修改行内元素会影响原行。

| 容易写出的代码 | 实际结果 | 要增删元素时 |
|---|---|---|
| `Arrays.asList(new int[]{1, 2})` | 长度为 **1** 的 `List<int[]>` | 先装箱，或循环逐个 `add` |
| `Arrays.asList(1, 2)` | 长度固定，能 `set`，不能 `add/remove` | `new ArrayList<>(Arrays.asList(1, 2))` |
| `List.of(1, 2)`（9+） | 不能增删或替换，拒绝 `null` | 用 `new ArrayList<>(…)` 包一层 |
| `Arrays.stream(a).boxed().toList()`（16+） | 不能增删或替换 | 用上表的 `toCollection(ArrayList::new)` |

[返回速查](#top) · [Arrays](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html) · [List](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) · [Stream](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Stream.html)

<a id="arrays"></a>

## 02　数组、矩阵与 DP 初始化

| 操作 | 写法 | 结果与开销 |
|---|---|---|
| 一维、二维、变长行 | `new int[n]` · `new int[m][n]` · `new int[m][]` | 数值默认 0，布尔默认 `false`，未分配的行是 `null` |
| 字面量 | `int[] a = {3, 1};` · `return new int[]{i, j};` | 返回时要写 `new int[]` |
| 填整段或一部分 | `Arrays.fill(a, -1)` · `Arrays.fill(a, l, r, 0)` | 原地填充，时间与写入长度成正比 |
| 复制、截短、扩容 | `a.clone()` · `Arrays.copyOf(a, n)` | 得到新数组，`int[]` 扩容部分补 0 |
| 取出下标 l 到 r−1 | `Arrays.copyOfRange(a, l, r)` | 新数组长 `r-l`。对合法的 l，r 超出末端时补默认值 |
| 批量搬移 | `System.arraycopy(src, i, dst, j, len)` | 从 i 复制 len 项到 j，允许同一数组内重叠 |
| 比内容 | `Arrays.equals(a, b)` · `Arrays.deepEquals(m1, m2)` | 一维用前者，嵌套数组用后者，最坏扫描全部元素 |
| 求和、最大值 | `Arrays.stream(a).asLongStream().sum()` · `Arrays.stream(a).max().orElse(0)` | O(n)。空数组返回 0 是否合适由题意决定 |

**二维数组要按行处理。** `matrix.clone()` 只复制外层。`Arrays.fill(matrix, new int[n])` 会让所有行指向同一个数组。

```java
int[][] dp = new int[3][4];
for (int[] row : dp) Arrays.fill(row, -1);
int[][] copy = new int[dp.length][];
for (int i = 0; i < dp.length; i++) copy[i] = dp[i].clone();
copy[0][0] = 7;                    // dp[0][0] 仍为 -1
```

**第 322 题 · 零钱兑换。** 正面额硬币凑出 `amount` 至多用 `amount` 枚，题目范围内可用 `amount + 1` 表示不可达。先 `Arrays.fill(dp, amount + 1)`，再令 `dp[0] = 0`。拿 `Integer.MAX_VALUE` 当哨兵时，更新前必须跳过不可达状态，否则加 1 会溢出。

[返回速查](#top) · [排序](#sort) · [二分](#search)

<a id="strings"></a>

## 03　String、字符与滑动窗口

| 操作 | 写法 | 要记住的返回值或边界 |
|---|---|---|
| 取字符、切片 | `s.charAt(i)` · `s.substring(l, r)` · `s.substring(l)` | 下标从 0 开始，切片右端不取。`"abcd".substring(1, 3)` 得 `"bc"` |
| 查位置 | `s.indexOf("ab", from)` · `s.lastIndexOf('a')` | 返回起点，未找到为 `-1`。从 from 开始查时仍返回原串下标 |
| 判等、比较字典序 | `s.equals(t)` · `Objects.equals(s, t)` · `s.compareTo(t)` | 第二种允许空引用，最后一种只看负、零、正 |
| 查子串、前后缀 | `s.contains(t)` · `s.startsWith(t)` · `s.endsWith(t)` | 返回 `boolean`，`contains` 接收字符序列 |
| 分割 | `s.trim().split("\\s+")` · `s.split("\\.")` · `s.split(",", -1)` | 参数是正则。依次按连续空白、字面点号、逗号切分，第三种保留末尾空项 |
| 替换、拼接 | `s.replace("a", "b")` · `String.join(",", words)` | 返回新串。`replaceAll` 的第一个参数是正则 |
| 字符分类 | `Character.isLetterOrDigit(c)` · `Character.toLowerCase(c)` | 适合双指针过滤。仅限 ASCII 数字时用 `c >= '0' && c <= '9'` |
| 转数字、转字符 | `c - '0'` · `(char) ('0' + d)` · `Integer.parseInt("42")` | 前两种用于单个 0–9，整个字符串用 `parseInt` |
| 计小写字母 | `int[] cnt = new int[26];` · `cnt[c - 'a']++;` | 仅限 `'a'..'z'`。第 438 题可用 `Arrays.equals(need, win)` 比较两个频次数组 |

**分割空行**　空串按空白分割会得到一个空字符串元素。若希望得到零个词，先判断 `s.trim().isEmpty()`。

**StringBuilder** 用于反复追加。`append` 追加单个字符均摊 O(1)，中间插删可能搬移后缀。`reverse()` 改动原对象，`toString()` 取出当前内容。

```java
StringBuilder sb = new StringBuilder();
sb.append("ab").append(3);         // "ab3"
sb.setCharAt(1, 'x');              // "ax3"
sb.deleteCharAt(sb.length() - 1);  // "ax"
sb.insert(0, 'z').delete(1, 2);    // "zx"
String reversed = sb.reverse().toString();  // "xz"
sb.setLength(0);                   // 清空，复用对象
```

**第 3 题 · 无重复字符的最长子串。** 每轮 `toString().indexOf(c)` 都可能复制和扫描整个窗口。改用 `last` 记录字符最后一次出现的位置，遇到重复字符时直接跳过旧位置。

```java
static int lengthOfLongestSubstring(String s) {
    Map<Character, Integer> last = new HashMap<>();
    int left = 0, best = 0;
    for (int right = 0; right < s.length(); right++) {
        Integer prev = last.put(s.charAt(right), right); // 返回旧下标
        if (prev != null) left = Math.max(left, prev + 1);
        best = Math.max(best, right - left + 1);
    }
    return best;
}
```

用 `"abba"` 手测。第二个 `b` 让 `left` 移到 2，最后的 `a` 上次在 0，`left` 仍取 `max(2, 1) = 2`。左端不能后退，否则会把两个 `b` 又放回窗口。哈希操作按平均 O(1) 计，总时间 O(n)，空间与不同字符数成正比。

`charAt` 和 `length()` 按 UTF-16 代码单元计。若题目按 Unicode 码点计数，先用 `int[] cp = s.codePoints().toArray();`，后续下标统一按码点计算。

[返回速查](#top) · [String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

<a id="list"></a>

## 04　ArrayList、Collections 与回溯

`List<Integer> list = new ArrayList<>();` 适合收集答案和按下标访问。`new ArrayList<>(10)` 只预留容量，初始 `size()` 仍为 0，第一次写入要用 `add`。

| 操作 | 写法 | 对 ArrayList 的影响 |
|---|---|---|
| 追加、插入、拼接 | `list.add(x)` · `list.add(i, x)` · `list.addAll(other)` | 末尾追加均摊 O(1)，头部或中间插入 O(n) |
| 读取、替换 | `list.get(i)` · `list.set(i, x)` | O(1)，`set` 返回旧值，要求 `0 <= i < size` |
| 查值、查下标 | `list.contains(x)` · `list.indexOf(x)` | O(n)，找不到分别返回 `false`、`-1` |
| 按位置删、按值删 | `list.remove(i)` · `list.remove(Integer.valueOf(x))` | 前者返回删掉的元素，后者删首个匹配值并返回是否成功 |
| 取一段 | `list.subList(l, r)` | 共享底层数据。独立保留用 `new ArrayList<>(list.subList(l, r))` |
| 反转、交换 | `Collections.reverse(list)` · `Collections.swap(list, i, j)` | 原地操作，分别为 O(n)、O(1) |
| 最小、最大、次数 | `Collections.min(list)` · `Collections.max(list)` · `Collections.frequency(list, x)` | O(n)，前两者要求非空 |
| 首尾元素 | `list.get(0)` · `list.get(list.size() - 1)` | 非空时可用。JDK 21 的 `List` 也有 `getFirst()`、`getLast()`、`removeLast()` |

**试一下 `[5, 0, 5]`。** `remove(0)` 删除下标 0 的元素，结果为 `[0, 5]`。重新从原列表执行 `remove(Integer.valueOf(0))` 删除值 0，结果为 `[5, 5]`。

**第 46 题 · 保存路径。** 下面截取回溯时的一次选择和撤销。`ans.add(path)` 会保存同一个对象的引用，最后清空路径时，已保存的结果也会跟着变空。

```java
List<List<Integer>> ans = new ArrayList<>();
List<Integer> path = new ArrayList<>();
path.add(7);                         // 做选择
ans.add(new ArrayList<>(path));      // 到达叶子，保存这一刻的路径
path.remove(path.size() - 1);        // 撤销选择，ans 仍为 [[7]]
```

路径里放的是 `Integer` 时浅拷贝就够了。若保存的是还会继续修改的 `int[]`，用 `rows.add(pathArray.clone())`。第 15 题收集三元组可直接写 `ans.add(Arrays.asList(a, b, c))`。

[返回速查](#top) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)

<a id="hash"></a>

## 05　HashMap、HashSet 与计数

**要记什么，决定值存什么。** 第 1 题存一个下标，第 3 题存最近下标，第 560 题存出现次数，第 128 题只关心是否出现，用 `Set` 即可。

| 目标 | 写法 | 返回值或注意点 |
|---|---|---|
| 建表 | `Map<Integer, Integer> map = new HashMap<>();` | 泛型用包装类型。下表假设不主动存 `null` |
| 判断、读取 | `map.containsKey(k)` · `map.get(k)` | 键不存在时 `get` 返回 `null`，直接赋给 `int` 会拆箱报错 |
| 缺失时按 0 读 | `map.getOrDefault(k, 0)` | 不会写入默认值。已有键映射到 `null` 时仍返回 `null` |
| 写入并取旧值 | `Integer old = map.put(k, v);` | 覆盖原值，首次写入返回 `null` |
| 保留最早下标 | `map.putIfAbsent(x, i)` | 已有非空值时保持原值 |
| 次数加一 | `map.put(x, map.getOrDefault(x, 0) + 1)` | 等价简写 `map.merge(x, 1, Integer::sum)` |
| 同键取最大值 | `map.merge(id, score, Math::max)` | 首次存 score，以后保留较大值 |
| 删除 | `map.remove(k)` · `map.remove(k, v)` | 前者返回旧值，后者仅在值匹配时删除并返回 `boolean` |
| 遍历 | `map.keySet()` · `map.values()` · `map.entrySet()` | 同时要键和值就遍历 `entrySet`，无须再次查表 |
| 去重、测重复 | `Set<Integer> seen = new HashSet<>();` · `if (!seen.add(x)) return true;` | 首次加入返回 `true`，已存在则返回 `false` |
| 查集合、删元素 | `seen.contains(x)` · `seen.remove(x)` | 都返回 `boolean`。`HashSet` 不保证遍历顺序 |

哈希分散良好时，常见的按键增删查平均 O(1)。`containsValue` 需要扫描。要按插入顺序遍历可用 `LinkedHashMap` 或 `LinkedHashSet`。需要查相邻键时看[有序集合](#search)。

**分组 · 一行代替「检查键、创建列表、再追加」。** 第 1 题若需要保存一个值的全部下标，可沿用下面的结构。第 49 题分组时，把键换成排序后的字符串即可。

```java
int[] nums = {3, 1, 3};
Map<Integer, List<Integer>> indices = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    indices.computeIfAbsent(nums[i], key -> new ArrayList<>()).add(i);
}
for (Map.Entry<Integer, List<Integer>> e : indices.entrySet()) {
    System.out.println(e.getKey() + " -> " + e.getValue()); // 3 -> [0, 2] 等
}
```

`getOrDefault(k, new ArrayList<>()).add(i)` 在键缺失时只会修改临时列表。`computeIfAbsent` 会把新列表存回表中。

**第 1 题 · 两数之和。** 只求一组下标时，每个数记一个位置即可。先查再写，`[3, 3]`、目标 6 会返回 `[0, 1]`，不会重复使用同一个元素。下面用 `long` 计算补数，避免极端值相减回绕。

```java
static int[] twoSum(int[] nums, int target) {
    Map<Long, Integer> pos = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        Integer j = pos.get((long) target - nums[i]);
        if (j != null) return new int[]{j, i};
        pos.put((long) nums[i], i);
    }
    return new int[0];
}
```

**第 560 题 · 和为 K 的子数组。** 设当前前缀和为 `sum`，每一个值为 `sum - k` 的旧前缀都对应一个答案。先查次数，再把当前前缀写入。否则 `k = 0` 时会把空区间也算进去。

```java
static long subarraySum(int[] nums, int k) {
    Map<Long, Integer> freq = new HashMap<>();
    freq.put(0L, 1);                // 尚未读入任何元素时，前缀和 0 出现过一次
    long sum = 0, ans = 0;
    for (int x : nums) {
        sum += x;
        ans += freq.getOrDefault(sum - k, 0);
        freq.merge(sum, 1, Integer::sum);
    }
    return ans;
}
```

`[1, -1, 1]`、`k = 1` 每步新增 `1、0、2` 个答案，共 3 个。`[0, 0]`、`k = 0` 也有 3 个。两段方法平均时间 O(n)，额外空间 O(n)。这里用 `long` 兼容大计数，提交第 560 题时按题签名返回 `int`，范围允许时用 `Math.toIntExact(ans)`。

**第 128 题 · 最长连续序列。** 先遍历去重后的集合。若 `seen.contains(x - 1)` 为真，说明 x 有前驱，跳过即可。只从起点向右查，每段只扫描一次。允许整个 `int` 值域时，前驱与后继要防止 `MIN_VALUE - 1` 和 `MAX_VALUE + 1` 回绕，可统一用 `Set<Long>` 和 `long x`。

[返回速查](#top) · [HashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html) · [Map](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html)

<a id="sort"></a>

## 06　排序、比较器与区间

| 数据 | 目标 | 写法 |
|---|---|---|
| `int[] a` | 整体升序、局部升序 | `Arrays.sort(a)` · `Arrays.sort(a, l, r)` |
| `int[] a` | 按降序读取 | 升序后从末尾向前遍历。基本类型数组不能传 `Comparator` |
| `Integer[] b` | 降序 | `Arrays.sort(b, Comparator.reverseOrder())` |
| `List<Integer> list` | 升序、降序 | `Collections.sort(list)` · `list.sort(Comparator.reverseOrder())` |
| `int[][] rows` | 按第 0 列升序 | `Arrays.sort(rows, Comparator.comparingInt(a -> a[0]))` |
| `List<String> words` | 先按长度，再按字典序 | `words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))` |
| `String s` | 按字符排序作为异位词分组键 | `char[] a = s.toCharArray(); Arrays.sort(a); String key = new String(a);` |

**比较结果为负，左参数排在前面。** 整数升序写 `Integer.compare(a, b)`，降序交换参数。用 `a - b` 比较 `Integer.MIN_VALUE` 和 1 会溢出。`long`、`double` 同理用 `Long.compare`、`Double.compare`。

```java
// 每行是 {id, score}。按分数降序，同分按 id 升序
int[][] items = {{5, 91}, {8, 95}, {2, 91}};
Arrays.sort(items, Comparator.comparingInt((int[] a) -> a[1])
                             .reversed()
                             .thenComparingInt(a -> a[0]));
// 顺序为 [8, 95]、[2, 91]、[5, 91]
```

这里 `reversed()` 只反转分数比较器。若放到 `thenComparingInt` 后面，就会反转整组比较规则。

**第 56 题 · 合并区间。** 闭区间 `[1, 3]` 与 `[3, 5]` 共用端点 3，应合并。下面先复制外层再排序，写入结果时再复制每个新区间，保持输入不变。

```java
static int[][] merge(int[][] intervals) {
    int[][] sorted = intervals.clone();
    Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
    List<int[]> rows = new ArrayList<>();
    for (int[] cur : sorted) {
        if (rows.isEmpty() || cur[0] > rows.get(rows.size() - 1)[1]) {
            rows.add(cur.clone());
        } else {
            int[] last = rows.get(rows.size() - 1);
            last[1] = Math.max(last[1], cur[1]);
        }
    }
    return rows.toArray(new int[0][]);
}
```

排序主导时间 O(n log n)，额外空间 O(n)。如果区间为左闭右开，且只合并有交集的非空区间，新开一段的判断改成 `cur[0] >= last[1]`。

[返回速查](#top) · [区间列表转数组](#convert)

<a id="heap"></a>

## 07　PriorityQueue 与 Top K

**堆顶是比较器中排第一的元素。** 保留最大的 k 个数时，最小的那个最先被淘汰，所以用小顶堆。保留最小的 k 个数时反过来。

| 操作 | 写法 | 结果或时间 |
|---|---|---|
| 小顶堆 | `PriorityQueue<Integer> pq = new PriorityQueue<>();` | 堆顶最小 |
| 大顶堆 | `new PriorityQueue<Integer>(Comparator.reverseOrder())` | 堆顶最大 |
| 按距离取最近项 | `PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));` | 假设每项为 `{节点, 距离}` |
| 加入、取走堆顶 | `pq.offer(x)` · `pq.poll()` | O(log n)，空堆 `poll()` 返回 `null` |
| 查看堆顶、数量 | `pq.peek()` · `pq.size()` | O(1)，空堆 `peek()` 返回 `null` |
| 查找、删除指定值 | `pq.contains(x)` · `pq.remove(x)` | O(n)，删除一个匹配项 |

**第 215 题 · 第 k 大，重复值照算。** 前提是 `1 <= k <= nums.length`。先把堆装满，之后只有比堆顶大的元素需要替换堆顶。

```java
static int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    for (int x : nums) {
        if (heap.size() < k) {
            heap.offer(x);
        } else if (x > heap.peek()) {
            heap.poll();
            heap.offer(x);
        }
    }
    return heap.peek();
}
```

`[3, 2, 3, 1, 2, 4, 5, 5, 6]`、`k = 4`，保留的数为 `4、5、5、6`，答案是 4。时间 O(n log(k+1))，额外空间 O(k)。

**取出有序结果**要连续 `poll()`，直接 `for-each` 遍历堆不保证有序。若要保留原堆，先 `new PriorityQueue<>(heap)`。元素入堆后不要直接修改参与比较的字段，堆不会自动调整位置。

[返回速查](#top) · [PriorityQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html)

<a id="deque"></a>

## 08　ArrayDeque 做栈、队列与双端队列

`Deque<Integer> dq = new ArrayDeque<>();`　左边是队首，右边是队尾。`ArrayDeque` 不接收 `null`。两端插入、删除均摊 O(1)，查找指定值 O(n)。

| 用途 | 放进去 | 取出并删除 | 只查看 |
|---|---|---|---|
| FIFO 队列，尾进头出 | `dq.offer(x)` | `dq.poll()` | `dq.peek()` |
| LIFO 栈，头进头出 | `dq.push(x)` | `dq.pop()` | `dq.peek()` |
| 明确操作队首 | `dq.offerFirst(x)` | `dq.pollFirst()` | `dq.peekFirst()` |
| 明确操作队尾 | `dq.offerLast(x)` | `dq.pollLast()` | `dq.peekLast()` |

**普通队列的两组方法**　`offer / poll / peek` 对应 `add / remove / element`。对有容量限制的队列，队满时 `offer` 返回 `false`，`add` 抛异常。

**队空时**，`poll`、`peek` 及其 First/Last 版本返回 `null`。`pop()`、`remove()`、`element()`、`getFirst()` 会抛异常。用 `!dq.isEmpty()` 先判断，或用 `Integer x = dq.poll();` 接住可空结果。`Queue<Integer> q = new ArrayDeque<>();` 也能做普通队列，静态类型 `Queue` 不提供 `push/pop`。

**第 739 题 · 每日温度。** 栈里保存尚未遇到更高温度的**下标**。栈底到栈顶温度不增。新温度更高时，弹出旧下标并计算间隔。

```java
static int[] dailyTemperatures(int[] t) {
    int[] ans = new int[t.length];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < t.length; i++) {
        while (!stack.isEmpty() && t[i] > t[stack.peek()]) {
            int j = stack.pop();
            ans[j] = i - j;
        }
        stack.push(i);
    }
    return ans;
}
```

`[70, 70, 71]` 得 `[2, 1, 0]`。用 `>=` 会把相同温度误算成升温。每个下标进栈一次，最多出栈一次，总时间 O(n)，栈空间 O(n)。

**第 239 题 · 滑动窗口最大值。** 仍然存下标。处理下标 i 时，先从队首删掉 `<= i-k` 的过期下标，再从队尾删掉值 `<= a[i]` 的下标，最后 `offerLast(i)`。窗口装满后，`a[dq.peekFirst()]` 就是当前最大值。每次看首尾前先判空。

[返回速查](#top) · [BFS 分层](#graph) · [ArrayDeque](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) · [Deque](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html)

<a id="search"></a>

## 09　二分边界、TreeSet 与 TreeMap

### 已排序数组，只要任意一个匹配位置

`int p = Arrays.binarySearch(a, x);` 要求 `a` 已按升序排列。命中时 `p >= 0`，重复值可能命中任一位置。未命中时，**插入点是 `-p - 1`**。时间 O(log n)。有序 `ArrayList<Integer>` 用 `Collections.binarySearch(list, x)`，返回规则相同。

| `a = [1, 3, 3, 5]` | 返回 p | 怎么读 |
|---|---|---|
| 查 3 | 1 或 2 | 无法直接确定左右边界 |
| 查 2 | -2 | 插入点 1 |
| 查 6 | -5 | 插入点 4，等于数组长度，不能再访问 `a[4]` |

### 第 34 题，找第一个和最后一个位置

查两次。`lower` 是第一个 `>= target` 的位置，`upper` 是第一个 `> target` 的位置。相等元素占据 `[lower, upper)`，数量为 `upper - lower`。找不到满足条件的位置时，边界可以等于 `a.length`。

```java
// strict 为 false 时找第一个 >= x，为 true 时找第一个 > x
static int bound(int[] a, int x, boolean strict) {
    int begin = 0, end = a.length;
    while (begin < end) {
        int mid = begin + (end - begin) / 2;
        boolean ok = strict ? a[mid] > x : a[mid] >= x;
        if (ok) end = mid;          // mid 仍可能是第一个满足条件的位置
        else begin = mid + 1;       // mid 及其左边都不满足条件
    }
    return begin;
}

static int[] searchRange(int[] nums, int target) {
    int lower = bound(nums, target, false);
    int upper = bound(nums, target, true);
    if (lower == upper) return new int[]{-1, -1};
    return new int[]{lower, upper - 1};
}
```

**为什么这里用 `end = mid`？** 每轮检查的元素在 `[begin, end)` 内，边界答案在 `[begin, end]` 内。`begin` 左边全部不满足，`end` 起向右全部满足。若 `mid` 满足，答案仍可能恰好是 `mid`。例如 `[1, 2]` 查 2，第一次 `mid = 1`，写成 `end = mid - 1` 会丢掉答案 1。

`[2, 2, 2]` 查 2 得 `lower = 0`、`upper = 3`，返回 `[0, 2]`。直接比较 `> x` 可避免 `x + 1` 在最大整数处溢出。两次二分仍为 O(log n)，空间 O(1)。

### 边插入边查前驱、后继

`NavigableSet<Integer> set = new TreeSet<>();`　·　`NavigableMap<Integer, Integer> map = new TreeMap<>();`。下表按自然升序，假设键为 `[1, 3, 5]`，查询 `x = 3`。

| 目标 | TreeSet 返回元素 | TreeMap 返回键 | 结果 |
|---|---|---|---|
| 严格小于 x 的最大值 | `set.lower(x)` | `map.lowerKey(x)` | 1 |
| 小于等于 x 的最大值 | `set.floor(x)` | `map.floorKey(x)` | 3 |
| 大于等于 x 的最小值 | `set.ceiling(x)` | `map.ceilingKey(x)` | 3 |
| 严格大于 x 的最小值 | `set.higher(x)` | `map.higherKey(x)` | 5 |

上述查找 O(log n)，无候选返回 `null`，用 `Integer` 接收。取非空集合两端用 `first()/last()`，取非空映射两端的键用 `firstKey()/lastKey()`。`TreeSet` 按比较结果去重，需要重复次数时可用 `TreeMap<值, 次数>`，次数降到 0 时删键。

[返回速查](#top) · [Arrays](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html) · [TreeSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeSet.html) · [TreeMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeMap.html)

<a id="graph"></a>

## 10　链表、树与图

| 场景 | 常用写法 | 最容易漏掉的一步 |
|---|---|---|
| 第 206 题，反转链表 | `ListNode next = cur.next; cur.next = prev; prev = cur; cur = next;` | 改指针前先保存原来的后继 |
| 第 21 题，合并链表 | `tail.next = a != null ? a : b;` | 循环结束接上剩余链表，使用哑节点时返回 `dummy.next` |
| 第 141、142 题，环检测 | `while (fast != null && fast.next != null)` | 移动后比较 `slow == fast`。两个节点的 `val` 相同不能证明相遇 |
| 第 236 题，最近公共祖先 | `if (root == null \|\| root == p \|\| root == q) return root;` | 比较题目传入的节点引用 |
| 第 200 题，网格坐标 | `Deque<int[]> q = new ArrayDeque<>(); q.offer(new int[]{r, c});` | 入队时就标记访问。`char[][]` 中陆地写 `'1'` |
| 四方向移动 | `int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};` | 用 `for (int[] d : dirs)` 遍历，先判边界再读格子 |

**第 102 题 · 二叉树层序遍历。** `TreeNode` 由题目提供。空根直接返回。先记下本层有几个节点，本轮只取这些节点，下一层留给下一轮。

```java
static List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> ans = new ArrayList<>();
    if (root == null) return ans;
    Queue<TreeNode> q = new ArrayDeque<>();
    q.offer(root);
    while (!q.isEmpty()) {
        int size = q.size();
        List<Integer> level = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            TreeNode node = q.poll();
            level.add(node.val);
            if (node.left != null) q.offer(node.left);
            if (node.right != null) q.offer(node.right);
        }
        ans.add(level);
    }
    return ans;
}
```

树 `[1, 2, 3]` 应得到 `[[1], [2, 3]]`。若循环条件写 `i < q.size()`，处理根节点后队列大小变成 2，左孩子可能混入第一层。时间 O(n)，不计返回结果时队列空间 O(w)，w 为最大层宽。

**第 207 题 · 课程表建图。** 一对 `[course, pre]` 表示先修 pre，边从 pre 指向 course。先为每个点各建一个列表，孤立点也要有位置。

```java
static boolean canFinish(int n, int[][] prerequisites) {
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
    int[] in = new int[n];
    for (int[] p : prerequisites) {
        graph.get(p[1]).add(p[0]);
        in[p[0]]++;
    }
    Queue<Integer> q = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (in[i] == 0) q.offer(i);
    int done = 0;
    while (!q.isEmpty()) {
        int u = q.poll();
        done++;
        for (int v : graph.get(u)) {
            if (--in[v] == 0) q.offer(v);
        }
    }
    return done == n;
}
```

3 门课，依赖 `[[1, 0], [0, 1]]`。虽然课程 2 可以完成，另外两门互相依赖，结果仍是 `false`。每个点和每条边最多处理一次。设 V 为课程数，E 为依赖数，时间和空间均为 O(V + E)。

[返回速查](#top) · [队列方法对照](#deque)

<a id="math"></a>

## 11　整数、数学函数与位运算

| 任务 | 写法 | 例子或边界 |
|---|---|---|
| 大数求和、相乘 | `long sum = (long) a + b + c;` · `long area = 1L * w * h;` | `w = h = 50_000` 时结果为 `2_500_000_000L`。乘完再转 long 已经晚了 |
| 比大小、求绝对差 | `Math.min(a, b)` · `Math.max(a, b)` · `Math.abs((long) a - b)` | 对 int 先转 long 再算。`Math.abs(Integer.MIN_VALUE)` 仍为负数 |
| 整除、向下取整 | `-3 / 2` · `Math.floorDiv(-3, 2)` | 前者得 -1，后者得 -2 |
| 非负整数向上取整 | `a / b + (a % b == 0 ? 0 : 1)` | 要求 `a >= 0` 且 `b > 0`，避免 `a + b - 1` 溢出 |
| 循环下标 | `Math.floorMod(i - 1, n)` | `n > 0` 时，`floorMod(-1, 5)` 为 4，`-1 % 5` 为 -1 |
| 整数与进制串 | `Integer.parseInt("101", 2)` · `Integer.toBinaryString(5)` | 得 5 和 `"101"`。十进制长整数用 `Long.parseLong(s)` |
| 统计二进制 1 | `Integer.bitCount(x)` · `Long.bitCount(y)` | `Integer.bitCount(13)` 为 3 |
| 取第 i 位 | `(x >>> i) & 1` | 从最低位 0 开始。`>>>` 高位补 0，`>>` 保留符号 |
| 设位、清位、翻转 | `x \| (1 << i)` · `x & ~(1 << i)` · `x ^ (1 << i)` | 表达式返回新值，需赋回变量才会修改 x |
| 去掉最低位的 1 | `x &= x - 1;` | 12 变 8。正整数满足 `(x & (x - 1)) == 0` 时是 2 的幂 |
| 取最低位的 1 | `x & -x` | 12 的二进制是 1100，结果为 4 |

**位移也看左操作数类型。** `1 << 32` 的结果为 1，因为 int 只使用位移距离的低 5 位。要表达 2³² 写 `1L << 32`。long 位移也只使用距离的低 6 位。

[返回速查](#top) · [Math](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) · [Integer](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Integer.html)

<a id="io"></a>

## 12　本地输入、输出与调试

**LeetCode 提交**保留题目给出的类名、方法名、参数和返回类型。这里的 `static` 方法方便本地测试，提交时把方法体放回题目模板，并带上用到的辅助方法。**IDEA 本地调试**可以单独写 `Main.java`。

下面的输入约定是先读数量 n，再读 n 个整数，允许空格、换行混用。输入 `5 3 1 4 1 5`，输出 `[1, 1, 3, 4, 5]`。

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
```

| 场景 | 写法 | 注意 |
|---|---|---|
| 读一个词、整数、长整数 | `sc.next()` · `sc.nextInt()` · `sc.nextLong()` | 默认按空白分隔 |
| 读整行，保留空格 | `while (sc.hasNextLine()) { String line = sc.nextLine(); }` | `nextInt()` 后的 `nextLine()` 会读完当前行剩余部分，可能是空串 |
| 一行数字转数组 | `Arrays.stream(line.trim().split("\\s+")).mapToInt(Integer::parseInt).toArray()` | 先判断 `line.trim().isEmpty()`，空行按题意返回 `new int[0]` 或跳过 |
| 打印一维、二维数组 | `Arrays.toString(a)` · `Arrays.deepToString(matrix)` | 直接打印 `int[]` 常看到 `[I@…` |
| 打印区间列表 | `Arrays.deepToString(rows.toArray())` | `List<int[]>` 的普通 `toString()` 不会自动展开每行 |

<a id="debug"></a>

## 报错与反例

| 看到的现象 | 先查这一点 | 怎么改 |
|---|---|---|
| `List<int[]>` 无法赋给 `List<Integer>` | `Arrays.asList(nums)` 中 nums 是 `int[]` | [逐个装箱或用 boxed](#convert) |
| `toArray(new int[0])` 编译失败 | `List<Integer>` 不能通过泛型 `toArray` 自动拆箱 | [用 mapToInt 或循环](#convert) |
| `ArrayStoreException` | 给 `List<int[]>` 传了 `new Integer[0]`，非空时行类型不匹配 | [改用 new int[0][]](#convert) |
| `UnsupportedOperationException` | 在定长或不可修改的列表上做了增删 | [复制到 ArrayList](#convert) |
| `IndexOutOfBoundsException` | `new ArrayList<>(n)` 后直接 `set(0, x)` | [先 add，容量和元素个数分开看](#list) |
| `NullPointerException` | `map.get`、`pq.peek`、`q.poll` 的空结果拆箱成了 `int` | [用 Integer 判空，计数则给默认值](#hash) |
| `ConcurrentModificationException` | 增强 for 中直接调用集合自身的 `remove` | 过滤用 `list.removeIf(x -> x < 0)`，遍历删除用该迭代器的 `remove()` |
| 相等的数字偶尔比较失败 | 两个 `Integer` 用了 `==`，比较到对象身份 | 值比较用 `Objects.equals(a, b)`。判断链表节点相遇仍用 [`==`](#graph) |
| 坐标重复却没有去重 | `HashSet<int[]>` 按数组身份区分，两个 `new int[]{1, 2}` 会存两次 | 网格用 `boolean[][] seen`，或在固定列数 cols 下用 `(long) r * cols + c` 作键 |
| 本地能编译，换环境找不到方法 | `List.getFirst()` 需要 21+，`Stream.toList()` 需要 16+ | 非空列表用 `get(0)`，收集用 [`collect`](#convert) |
| 答案里的每条路径都一样 | 反复保存的是同一个可变对象 | [列表复制，数组 clone](#list) |
| 二分死循环或漏答案 | 两个元素时，某个分支没缩小区间或删掉候选 | 用 `[1, 2]` 分别查 0、1、2、3，[核对 begin 和 end](#search) |

[回到顶部速查表](#top)
