import java.util.*;

/**
 * 【题目】课程表（Course Schedule，LeetCode 207 / 210）
 * 【要解决】n 门课 + 先修关系，判断能否修完（有向图是否有环）；
 *         follow-up：输出一门合法修课顺序（拓扑序）。
 * 【思路关键词】建图 + DFS 三色标记判环；走完时入栈，弹栈得到拓扑序。
 */
public class CourseScheduleSkeleton {
    // 图：先修完这门课之后，接下来可以修哪些课
    private final List<List<Integer>> graph = new ArrayList<>();

    // 三种状态：0 还没访问，1 正在当前这条路上，2 已经走完
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int DONE = 2;
    private int[] state;
    // 拓扑序：课「走完」时入栈，最后弹栈就是修课顺序
    private final Deque<Integer> stack = new ArrayDeque<>();

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: 建图，初始化每门课的状态，再从还没访问过的课开始 DFS
        graph.clear();
        stack.clear();
        state = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
            state[i] = UNVISITED;
        }
        for (int i = 0; i < prerequisites.length; i++) {
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == UNVISITED && hasCycle(i)) {
                return false;
            }
        }
        return true;
    }

    // 有环返回空数组；否则返回一个合法拓扑序
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (!canFinish(numCourses, prerequisites)) {
            return new int[0];
        }
        int[] order = new int[numCourses];
        int i = 0;
        while (!stack.isEmpty()) {
            order[i++] = stack.pop(); // 倒序弹出
        }
        return order;
    }

    private boolean hasCycle(int course) {
        // TODO: 检查从这门课出发会不会遇到环
        // 返回 true 表示有环，返回 false 表示从这里出发没有环
        if (state[course] == VISITING) {
            return true;
        }
        if (state[course] == DONE) {
            return false;
        }
        state[course] = VISITING;
        for (int neighbor : graph.get(course)) {
            if (hasCycle(neighbor)) {
                return true;
            }
        }
        state[course] = DONE;
        stack.push(course); // 后继都处理完再入栈
        return false;
    }

    public static void main(String[] args) {
        CourseScheduleSkeleton solver = new CourseScheduleSkeleton();

        System.out.println(solver.canFinish(2, new int[][] {{1, 0}}));             // 期望 true
        System.out.println(solver.canFinish(2, new int[][] {{1, 0}, {0, 1}}));    // 期望 false
        System.out.println(solver.canFinish(3, new int[][] {}));                  // 期望 true
        System.out.println(solver.canFinish(5, new int[][] {{1, 0}, {2, 1}}));    // 期望 true
        System.out.println(solver.canFinish(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}})); // 期望 true

        System.out.println(Arrays.toString(solver.findOrder(2, new int[][] {{1, 0}}))); // 期望 [0, 1]
        System.out.println(Arrays.toString(solver.findOrder(2, new int[][] {{1, 0}, {0, 1}}))); // 期望 []
        System.out.println(Arrays.toString(solver.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}})));
    }
}