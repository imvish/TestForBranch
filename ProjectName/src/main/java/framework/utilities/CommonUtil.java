package framework.utilities;

public class CommonUtil {
    public static String nonNull(String s, String def) {
        return (s == null || s.isEmpty()) ? def : s;
    }
}
