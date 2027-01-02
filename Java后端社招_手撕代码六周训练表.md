# Java 后端社招手撕代码 · 六周训练表

**第一轮目标**　能在空白编辑器里读懂陌生题、解释思路、写出可运行的 Java、主动找反例，并在条件改变时修改实现。按每天 60 分钟设计，每周练 6 天，第 7 天休息或补缺。题量和限时是个人训练建议，不代表公司考题频率或录用标准。

## 先做一次诊断

先独立写 [3 无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/description/)，限时 30 分钟，不展开题解。把它计入第一周，第 2 天可改练变式。

- **想不到解法**　先给出能跑的暴力解，找出重复工作。学习时卡住 10 分钟，只看一个关键提示，关掉提示从头写。盲测全程不看提示。
- **知道怎么做但写不完**　当天只练最慢的一段，例如更新下标、遍历集合或处理空输入。隔天在空白文件重写。
- **能写完但测不对**　保留能让程序出错的最短输入，先预测结果，再逐行跟踪变量。
- **一次写对且能解释**　直接改需求。返回最早出现的最长子串，再改为每个字符最多出现两次。基础题可压缩，腾出的时间练没见过的题。

## 每天怎么练

| 时段 | 做什么 | 结束时要能给出的结果 |
|---|---|---|
| 0–10 分钟 | 复习一道到期错题 | 不看旧代码，写出上次出错的部分和反例 |
| 10–15 分钟 | 读新题，向面试官复述 | 输入规模、空值与重复值约定、能否改原数据、一个朴素解，以及优化后要始终维持的条件 |
| 15–35 分钟 | 在空白文件写 Java | 关闭 AI 和自动补全。写前讲方案，关键分支讲理由，过程中不必逐行念代码 |
| 35–40 分钟 | 先手测再运行 | 普通例、边界例、专门挑战思路的反例各一个。说清时间和额外空间开销 |
| 40–60 分钟 | 修错、改条件、记录 | 改一条约束并重写受影响的部分。记下第一次独立写对的耗时和最小反例 |

工程题可把中间 30 分钟延长到 40 分钟，最后留 10 分钟复盘。每周至少一次从 `public class Main` 开始写，自己约定输入格式、读取标准输入并输出结果。例如读入一行包含空格的字符串，打印最长无重复子串的长度。

**复习规则**　次日口述关键条件，第三天重写出错部分，第七天从零重写或做变式。一道题如果用过提示，先记为“借助提示”。隔周能独立写对并且能解释，才记为“掌握”。错题积压时优先用下一次新题时间完整重写。

## 每周清单

前 4 天的链接直达力扣原题。右侧问题留到写完再看。第 5 天写一个小类，第 6 天隐藏分类限时练习。如果盲测题已经做过，从[力扣热题 100](https://leetcode.cn/studyplan/top-100-liked/) 另挑一道没做过的中等题，尽量让同伴代选。第 7 天不安排新题。

### 第 1 周 · 哈希、滑动窗口、双指针、前缀和

- [x] 第 1 天　[1 两数之和](https://leetcode.cn/problems/two-sum/description/)　要用同一个下标两次吗？用 `[3,3]` 测试插入和查询的先后顺序。
- [x] 第 2 天　[3 无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/description/)　用 `abba` 解释左边界为何不能后退。若要求返回最早的最长子串，哪里要改？
- [x] 第 3 天　[15 三数之和](https://leetcode.cn/problems/3sum/description/)　用 `[-2,0,0,2,2]` 说明怎样防止重复答案。能否修改原数组？
- [x] 第 4 天　[560 和为 K 的子数组](https://leetcode.cn/problems/subarray-sum-equals-k/description/)　`[1,-1,1]`、`k=1` 有三个答案。为什么不能根据当前和的大小决定窗口收缩？
- [ ] 第 5 天　[Java 实现 1 · 按用户限流](#java-1)。先写最小可运行版，再答追问。
- [x] 第 6 天　[打开盲测 1](https://leetcode.cn/problems/longest-consecutive-sequence/description/)。用下方记录表打分。

### 第 2 周 · 链表与指针

- [x] 第 1 天　[206 反转链表](https://leetcode.cn/problems/reverse-linked-list/description/)　在纸上画三节点。修改 `next` 前，怎样确保剩余节点还能找到？
- [x] 第 2 天　[21 合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/description/)　一边为空如何处理？值相同时要求左侧优先，哪个比较符号要变？
- [x] 第 3 天　[141 环形链表](https://leetcode.cn/problems/linked-list-cycle/description/)　怎么区分两个值相同的节点和同一个节点？试一条自环。
- [x] 第 4 天　[19 删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/description/)　只走一趟。试删头、删尾、删唯一节点，解释两个指针的距离。
- [ ] 第 5 天　[Java 实现 2 · LRU 缓存](#java-2)。先写最小可运行版，再答追问。
- [x] 第 6 天　[打开盲测 2](https://leetcode.cn/problems/find-all-anagrams-in-a-string/description/)。用下方记录表打分。

### 第 3 周 · 二分、区间与堆

- [x] 第 1 天　[704 二分查找](https://leetcode.cn/problems/binary-search/description/)　先写搜索区间定义，证明每轮都会缩小。试长度为 2 且目标不存在。
- [x] 第 2 天　[34 在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/description/)　全是目标值怎么办？如果目标为 `Integer.MAX_VALUE`，还能直接加 1 吗？
- [x] 第 3 天　[56 合并区间](https://leetcode.cn/problems/merge-intervals/description/)　`[1,3]` 和 `[3,5]` 是否相交？若业务改为左闭右开，怎么改判断？
- [x] 第 4 天　[215 数组中的第 K 个最大元素](https://leetcode.cn/problems/kth-largest-element-in-an-array/description/)　重复值算几次？数据只能读一遍，内存最多保留 K 项，如何做？
- [ ] 第 5 天　[Java 实现 3 · 地图候选 Top K](#java-3)。先写最小可运行版，再答追问。
- [x] 第 6 天　[打开盲测 3](https://leetcode.cn/problems/linked-list-cycle-ii/description/)。用下方记录表打分。

### 第 4 周 · 树与图

- [x] 第 1 天　[102 二叉树的层序遍历](https://leetcode.cn/problems/binary-tree-level-order-traversal/description/)　为什么本层开始时要记下队列长度？试空树和单边树。
- [x] 第 2 天　[236 二叉树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/description/)　用一句话定义每次递归的返回值。如果其中一个节点可能不存在，如何处理？
- [x] 第 3 天　[200 岛屿数量](https://leetcode.cn/problems/number-of-islands/description/)　什么时候标记已访问？原网格不能改时怎么办？极深的路径怎样避开递归栈限制？
- [x] 第 4 天　[207 课程表](https://leetcode.cn/problems/course-schedule/description/)　用一个独立节点加一组循环依赖测试。怎样进一步返回一种合法的修课顺序？
- [ ] 第 5 天　[Java 实现 4 · 有界阻塞队列](#java-4)。先写最小可运行版，再答追问。
- [x] 第 6 天　[打开盲测 4](https://leetcode.cn/problems/search-in-rotated-sorted-array/description/)。用下方记录表打分。

### 第 5 周 · 栈与回溯

- [x] 第 1 天　[20 有效的括号](https://leetcode.cn/problems/valid-parentheses/description/)　`([)]` 的左右括号数量相同，为什么仍然非法？试只有一个右括号。
- [x] 第 2 天　[739 每日温度](https://leetcode.cn/problems/daily-temperatures/description/)　用 `[70,70,71]` 说明相等温度的处理。为什么总操作次数是线性的？
- [x] 第 3 天　[46 全排列](https://leetcode.cn/problems/permutations/description/)　每个递归分支结束后恢复什么？为什么不能把同一个可变列表反复加入结果？
- [x] 第 4 天　[39 组合总和](https://leetcode.cn/problems/combination-sum/description/)　同一个数可重复选，如何避免把 `[2,3]` 和 `[3,2]` 都计入？
- [ ] 第 5 天　[Java 实现 5 · 合并并发查询](#java-5)。先写最小可运行版，再答追问。
- [ ] 第 6 天　[打开盲测 5](https://leetcode.cn/problems/binary-tree-right-side-view/description/)。用下方记录表打分。

### 第 6 周 · 动态规划

- [x] 第 1 天　[53 最大子数组和](https://leetcode.cn/problems/maximum-subarray/description/)　说明“必须以当前位置结束”和“截至当前位置最优”的区别。测试全负数。
- [x] 第 2 天　[198 打家劫舍](https://leetcode.cn/problems/house-robber/description/)　如果只保留两个变量，更新顺序会不会覆盖旧值？试 `[2,1,1,2]`。
- [ ] 第 3 天　[322 零钱兑换](https://leetcode.cn/problems/coin-change/description/)　不可达用什么值表示？试 `[2]` 凑 3，再试金额 0。
- [ ] 第 4 天　[300 最长递增子序列](https://leetcode.cn/problems/longest-increasing-subsequence/description/)　先写出 O(n²) 的状态定义，再考虑优化。严格递增改成非递减时，重复值怎样处理？
- [ ] 第 5 天　[Java 实现 6 · 额度占用与释放](#java-6)。先写最小可运行版，再答追问。
- [ ] 第 6 天　[打开盲测 6](https://leetcode.cn/problems/word-break/description/)。用下方记录表打分。

## 六道 Java 实现题

以下为自拟练习，均先限定在单进程内。先定义接口与行为，再动手实现。每题末尾的链接指向已有的 Java 社招学习目录，适合写完后复习。

<a id="java-1"></a>

### 1 · 按用户限流

实现 `boolean allow(String userId, long nowMs)`。同一用户在过去 1,000 毫秒内最多放行两次，只统计放行记录。窗口左开右闭，时间按调用顺序不递减，允许同毫秒多次调用。先写单线程版。

- **验收**　用户 A 依次在 `0, 0, 999, 1000` 调用，应得到 `true, true, false, true`。用户 B 的首次调用独立放行。
- **追问**　同时到达的请求怎样避免都通过？用户一直不再访问，怎样清理状态？多实例下哪些操作需要一起完成？
- [对照原目录 · REDIS-10 限流计数](java_interview_20261207/大厂Java社招_学习目录_图文版.html#redis-10)

<a id="java-2"></a>

### 2 · LRU 缓存

按 [146 LRU 缓存](https://leetcode.cn/problems/lru-cache/description/) 的接口实现 `get` 和 `put`，这轮练习要求自己维护双向链表和哈希索引。读命中和更新已有键都会改变访问次序，未命中返回 -1。

- **验收**　容量 2，按顺序写入 `(1,10), (2,20)`，读键 1，再写入 `(3,30)`。此时读键 2 应为 -1。再单测容量 1、更新旧值、反复读同一键。
- **追问**　为什么已知节点时移到头部能在常数时间完成？读命中时能不能只加读锁？
- [对照原目录 · JAVA-02-K5 双向链表](java_interview_20261207/大厂Java社招_学习目录_图文版.html#java-02-k5)

<a id="java-3"></a>

### 3 · 地图候选 Top K

输入一批 `(poiId, score)`，两个字段均为整数。相同地点保留最高分，最终按分数降序、同分按 ID 升序，返回前 K 个不同地点的 ID。先允许保存所有去重结果。

- **验收**　给定 `(8,90), (2,91), (8,95), (5,91)`，K 为 2 时输出 `[8,2]`。K 为 0 时返回空，K 为 5 时返回 `[8,2,5]`。
- **追问**　若先去重再维护大小为 K 的堆，堆顶应该是哪项？分别说明去重、选取、输出排序的成本。若输入已经去重且只能读一遍，如何减少内存？
- [对照原目录 · JAVA-02-K2 堆与 Top K](java_interview_20261207/大厂Java社招_学习目录_图文版.html#java-02-k2)

<a id="java-4"></a>

### 4 · 有界阻塞队列

用 `ReentrantLock` 和两个 `Condition` 实现固定正容量的 FIFO 队列，提供 `put(T item)` 与 `T take()`，两者均可抛出 `InterruptedException`。满时等空间，空时等数据。

- **验收**　容量 1，放 A 后另一线程放 B 应等待。取走 A 后 B 能放入，下次取到 B。再测空队列等待被中断，后续操作仍能完成。测试线程要设超时，避免错误实现让测试一直挂住。
- **追问**　被唤醒后为什么仍要循环检查条件？异常和中断路径如何确保释放锁？能否让多个生产者和消费者都取得进展？
- [对照原目录 · CONC-04-K4 条件队列](java_interview_20261207/大厂Java社招_学习目录_图文版.html#conc-04-k4)

<a id="java-5"></a>

### 5 · 合并并发查询

实现 `CompletableFuture<V> load(K key)`。同一个键在一次后端查询尚未完成时收到的请求共享这次查询。不同键可以并行。完成后不缓存结果，失败后允许重试。

- **验收**　用可控的假查询阻塞第一次调用，确保同键的 10 次请求都已加入，再放行。底层计数应为 1，调用方均拿到结果。另测失败后再次调用会发起新查询，同时键 B 无须等待键 A。
- **追问**　任务提交被拒绝时如何通知等待者并清理记录？一个调用者主动超时能否影响其他人？旧查询结束时如何避免删掉同键的新查询？
- [对照原目录 · REDIS-03-K2 请求合并](java_interview_20261207/大厂Java社招_学习目录_图文版.html#redis-03-k2)

<a id="java-6"></a>

### 6 · 额度占用与释放

实现一个额度桶，初始可用额度 800 分。提供 `reserve(requestId, cents)` 和 `release(requestId)`。只接受正整数金额。请求号绑定金额，同号同金额重试返回已有状态，同号改金额拒绝。释放只对已占用的请求生效，已释放的请求不能重占。第一版只需要一个桶。

- **验收**　两个不同请求并发各占用 600 分，只能一个成功，剩 200。重试成功请求仍剩 200。对它连续释放两次后剩 800。再重试原请求仍为已释放，余额不变。
- **追问**　哪一步决定操作成功？进程崩溃后，如何让请求状态和额度修改一起持久化？如果改成跨天释放，该恢复哪个桶？
- [对照原目录 · USER-04 额度校验与占用](java_interview_20261207/大厂Java社招_学习目录_图文版.html#user-04)

## 盲测记录

把 30 分钟作为算法题训练目标。计时包含讲思路、编码与测试。每次只记录第一次独立作答的表现。若有提示、超时或未通过测试，即使后来改对也保留首次结果。

| 周次 | 想到方案 / 总耗时 | 独立通过？ | 最小反例或卡点 | 修改要求后还能做吗？ | 第七天复测 |
|---|---|---|---|---|---|
| 1 | | | | | |
| 2 | | | | | |
| 3 | | | | | |
| 4 | | | | | |
| 5 | | | | | |
| 6 | | | | | |

**下一轮怎么选**　最近 5 道陌生中等题中，若至少 4 道能在 30 分钟内独立写对、主动手测、解释复杂度，再随机抽两道工程题，各用 40 分钟写出可运行版本。两项都达标后，重点转向模拟面试和目标岗位专项。否则根据最常见卡点调整下一周。

| 反复出现的卡点 | 下一步只加这一项训练 |
|---|---|
| 看到标签就会，去掉标签就不会 | 拿两道表面相似的题，分别解释为什么能用或不能用同一算法。例如第 3 题与第 560 题的窗口能否单向收缩 |
| 思路正确，Java 写不出来 | 选用到的 API，在空文件写 10 行可运行示例。重点练 `HashMap`、`ArrayDeque`、`PriorityQueue` 和比较器 |
| 正常样例通过，边界错 | 写代码前先选一个能推翻错误做法的输入。对照暴力解跑几组短输入 |
| 会独立解题，一说就乱 | 录一段 90 秒讲解。依次讲朴素方案的重复工作、优化后始终成立的条件、最坏情况和边界 |
