import java.util.*;

/**
 * 【题目】单位换算（Unit Converter）
 * 【要解决】给定一组换算关系（如 1 hour = 60 minute），问从一个单位换到另一个单位乘多少；
 *         无法换算则返回 -1。
 * 【思路关键词】建双向图 + DFS/BFS 沿路径把倍率连乘；注意同单位、不可达、防环 visited。
 */
public class UnitConverterSkeleton {
    // 图：从一个单位，能直接换到哪些单位，各自乘多少
    private final Map<String, Map<String, Double>> graph = new HashMap<>();

    // facts 里每一条是 {起始单位, 目标单位, 倍数}
    // 例如 {"hour", "minute", "60"} 表示 1 hour = 60 minutes
    public UnitConverterSkeleton(List<String[]> facts) {
        for (String[] fact : facts) {
            String from = fact[0];
            String to = fact[1];
            double factor = Double.parseDouble(fact[2]);
            graph.computeIfAbsent(from, k -> new HashMap<>()).put(to, factor);
            graph.computeIfAbsent(to, k -> new HashMap<>()).put(from, 1.0 / factor);
        }
    }

    public double convert(double value, String from, String to) {
        if (!graph.containsKey(from) || !graph.containsKey(to)) {
            return -1;
        }
        if (from.equals(to)) {
            return value;
        }
        return dfs(from, to, value, new HashSet<>());
    }

    private double dfs(String current, String target, double product, Set<String> visited) {
        if (current.equals(target)) {
            return product;
        }
        if (!graph.containsKey(current) || visited.contains(current)) {
            return -1;
        }
        visited.add(current);
        Map<String, Double> currentMap = graph.get(current);
        for (Map.Entry<String, Double> entry : currentMap.entrySet()) {
            String next = entry.getKey();
            double factor = entry.getValue();
            double result = dfs(next, target, product * factor, visited);
            if (result != -1) {
                return result;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        List<String[]> facts = List.of(
            new String[] {"hour", "minute", "60"},
            new String[] {"minute", "second", "60"},
            new String[] {"meter", "centimeter", "100"}
        );
        UnitConverterSkeleton converter = new UnitConverterSkeleton(facts);
        System.out.println(converter.convert(2, "hour", "second"));        // 期望 7200
        System.out.println(converter.convert(1, "second", "minute"));      // 期望 0.0166...
        System.out.println(converter.convert(1, "hour", "meter"));         // 期望 -1
        System.out.println(converter.convert(5, "hour", "hour"));          // 期望 5
        System.out.println(converter.convert(1, "hour", "day"));           // 期望 -1
        System.out.println(converter.convert(100, "centimeter", "meter")); // 期望 1
    }
}
