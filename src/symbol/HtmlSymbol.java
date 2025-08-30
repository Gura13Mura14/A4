package symbol;

import java.util.*;

public class HtmlSymbol {

    private static final Map<String, List<String>> tagProperties = new HashMap<>();

    static {
        // فقط خصائص <img>
        tagProperties.put("img", Arrays.asList("src", "alt", "width", "height", "title"));
    }

    public static boolean isValidProperty(String tagName, String propertyName) {
        if (!tagProperties.containsKey(tagName)) {
            return true; // تجاهل العناصر غير img
        }

        List<String> properties = tagProperties.get(tagName);
        return properties.contains(propertyName);
    }

}
