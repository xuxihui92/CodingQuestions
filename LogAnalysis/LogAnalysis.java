import java.util.HashMap;
import java.util.Map;

/**
 * 【题目】日志分析（Log Analysis）
 * 【要解决】解析访问日志行，统计：各 HTTP status 次数、各 IP 次数、访问最多的 IP、
 *         5xx 占总请求的比例；坏行跳过。
 * 【思路关键词】按空格拆字段；HashMap 计数；再扫一遍求 topIp 与 5xx ratio。
 */
public class LogAnalysis {
    public static class Result {
        public Map<Integer, Integer> statusCounts = new HashMap<>();
        public Map<String, Integer> ipCounts = new HashMap<>();
        public String topIp = "";
        public double fiveXxRatio = 0.0;
    }

    public Result analyze(String[] logs) {
        Result result = new Result();
        if (logs == null) {
            return result;
        }

        for (String line : logs) {
            if (line == null) {
                continue;
            }
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 6) {
                continue;
            }

            int status;
            try {
                status = Integer.parseInt(parts[4]);
            } catch (NumberFormatException e) {
                continue;
            }

            String ip = parts[1];
            result.statusCounts.put(status, result.statusCounts.getOrDefault(status, 0) + 1);
            result.ipCounts.put(ip, result.ipCounts.getOrDefault(ip, 0) + 1);
        }

        int maxIpCount = 0;
        for (Map.Entry<String, Integer> entry : result.ipCounts.entrySet()) {
            if (entry.getValue() > maxIpCount) {
                maxIpCount = entry.getValue();
                result.topIp = entry.getKey();
            }
        }

        int totalStatusCount = 0;
        int totalFiveXxCount = 0;
        for (Map.Entry<Integer, Integer> entry : result.statusCounts.entrySet()) {
            int status = entry.getKey();
            int count = entry.getValue();
            if (status >= 500 && status <= 599) {
                totalFiveXxCount += count;
            }
            totalStatusCount += count;
        }
        if (totalStatusCount > 0) {
            result.fiveXxRatio = (double) totalFiveXxCount / totalStatusCount;
        }
        return result;
    }

    public static void main(String[] args) {
        LogAnalysis analyzer = new LogAnalysis();
        String[] logs = {
            "2026-12-16T10:00:01 10.0.0.1 GET /api 200 12",
            "2026-12-16T10:00:02 10.0.0.2 POST /login 500 30",
            "bad line",
            "2026-12-16T10:00:03 10.0.0.1 GET /api 404 8",
            "2026-12-16T10:00:04 10.0.0.2 GET /api 503 20"
        };

        Result result = analyzer.analyze(logs);
        System.out.println(result.statusCounts); // 期望 {200=1, 404=1, 500=1, 503=1}，顺序可以不同
        System.out.println(result.topIp);        // 期望 10.0.0.1 或 10.0.0.2，两者并列
        System.out.println(result.fiveXxRatio);  // 期望 0.5

        Result empty = analyzer.analyze(new String[] {});
        System.out.println(empty.statusCounts);  // 期望 {}
        System.out.println(empty.topIp);         // 期望空字符串
        System.out.println(empty.fiveXxRatio);   // 期望 0.0
    }
}
