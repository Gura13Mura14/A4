package setup;

import AST.*;
import AST.css.ProductDetailASTCss;
import AST.css.ProductListASTCss;
import AST.css.Stylesheet;
import AST.html.*;
import CodeGen.*;

import java.util.List;
import java.util.Map;

public class CodeGenRunner {

    // هنا تضيف AST لكل component مع اسم الملف و CSS الخاص به
    private static final Map<String, List<ASTNode>> componentHtmlASTs = Map.of(
            "product-list", ProductListAST.nodes,
            "product-detail", ProductDetailAST.nodes,
            "add-product", AddProductAST.nodes,
            "product-page", ProductPageAST.nodes
          //  "app", AppAST.nodes
    );

    private static final Map<String, Stylesheet> componentCssASTs = Map.of(
            "product-list", ProductListASTCss.css,
            "product-detail", ProductDetailASTCss.css
        //    "app", AppAST.css
    );

    private static final Map<String, List<ASTNode>> componentTSASTs = Map.of(
            "product-list", ProductListASTTs.nodes,
            "product-detail", ProductDetailASTTs.nodes,
            "add-product", AddProductASTTs.nodes,
            "product-page", ProductPageASTTs.nodes
            // "app", AppASTTs.nodes
    );

    public static void run() {
        System.out.println("[CodeGenRunner] Generating all component files...");

        // مثال داخل run()
        componentHtmlASTs.forEach((name, htmlNodes) -> {
            Stylesheet cssAst = componentCssASTs.get(name);
            String html = new HtmlGen().generate(htmlNodes);
            String css  = cssAst == null ? "" : new CssGen().generate(cssAst);

            List<ASTNode> tsNodes = componentTSASTs.get(name);
            String js = tsNodes == null ? "" : new TypeScriptGen().generate(tsNodes, new GenCtx()).js;
           // String js = " ";
            ProgramWriter.writePage(name, html, js, css);
        });


        System.out.println("✅ All components generated in setup.out/pages and setup.out/assets/styles.css");
    }

    public static void main(String[] args) {
        run();
    }
}
