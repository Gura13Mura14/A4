package CodeGen;

import java.io.IOException;
import java.nio.file.*;

public class ProgramWriter {

    private static void ensureDirs() throws IOException {
        Files.createDirectories(Paths.get("src/setup.out/pages"));
        Files.createDirectories(Paths.get("src/setup.out/assets"));
    }

    public static void writePage(String pageName, String htmlBody, String jsBody, String cssBody) {
        try {
            ensureDirs();

            // CSS
            Path css = Paths.get("src/setup.out/assets/styles.css");
            Files.writeString(css, cssBody == null ? "" : cssBody);

            // HTML (بدون سكربت تلقائي)
            String fullHtml = """
                    <!doctype html>
                    <html lang="en">
                    <head>
                      <meta charset="utf-8"/>
                      <meta name="viewport" content="width=device-width, initial-scale=1"/>
                      <title>%s</title>
                      <link rel="stylesheet" href="../assets/styles.css"/>
                    </head>
                    <body>
                    %s
                    </body>
                    </html>
                    """.formatted(
                    pageName,
                    htmlBody == null ? "" : htmlBody
            );

            Path html = Paths.get("src/setup.out/pages/" + pageName + ".html");
            Files.writeString(html, fullHtml);

            // JS
            Path js = Paths.get("src/setup.out/pages/" + pageName + ".js");
            Files.writeString(js, jsBody == null ? "" : jsBody);

            System.out.println("[CodeGen] wrote: " + html.toAbsolutePath());
            System.out.println("[CodeGen] wrote: " + js.toAbsolutePath());
            System.out.println("[CodeGen] wrote: " + css.toAbsolutePath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
