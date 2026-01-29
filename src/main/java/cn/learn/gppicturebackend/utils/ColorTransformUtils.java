package cn.learn.gppicturebackend.utils;

/**
 * @ClassName ColorTransformUtils
 * @Description 颜色格式转换
 * @Author HeGuoping He
 * @Date 2026/1/27
 * @Version JDK17
 */
public class ColorTransformUtils {
    private ColorTransformUtils() {

    }
    /**
     * @Param color
     * @Return double
     * @Description TODO 对于省略0的形式
     * @Author He Guoping
     * @Date 2026/1/27 18:05
     */
    public static String getStandardColor(String color) {
        // 检查输入是否为空
        if (color == null || color.isEmpty()) {
            return "0x000000";
        }

        // 移除可能的 "0x" 或 "ox" 前缀（不区分大小写）
        String cleanColor = color.toLowerCase();
        if (cleanColor.startsWith("0x") || cleanColor.startsWith("ox")) {
            cleanColor = cleanColor.substring(2);
        }

        // 如果已经是6位或7位（带#号），直接返回
        if (cleanColor.length() == 6 && color.length() >= 6) {
            return "0x" + cleanColor;
        }

        // 处理不足6位的情况
        if (cleanColor.length() < 6) {
            // 补充零到6位（在末尾补0）
            StringBuilder sb = new StringBuilder(cleanColor);
            while (sb.length() < 6) {
                sb.append('0');
            }
            return "0x" + sb.toString();
        }

        // 如果超过6位，只取前6位
        if (cleanColor.length() > 6) {
            return "0x" + cleanColor.substring(0, 6);
        }

        // 默认返回黑色
        return "0x000000";
    }
}
