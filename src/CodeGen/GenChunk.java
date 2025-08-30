package CodeGen;

public class GenChunk {
    public final String html;
    public final String js;
    public final String css;

    public GenChunk(String html, String js, String css) {
        this.html = html == null ? "" : html;
        this.js   = js   == null ? "" : js;
        this.css  = css  == null ? "" : css;
    }

    public static GenChunk empty() {
        return new GenChunk("", "", "");
    }

    public GenChunk plus(GenChunk other) {
        return new GenChunk(
                this.html + other.html,
                joinLines(this.js, other.js),
                joinLines(this.css, other.css)
        );
    }

    private static String joinLines(String a, String b) {
        if (a.isEmpty()) return b;
        if (b.isEmpty()) return a;
        return a + "\n" + b;
    }
}
