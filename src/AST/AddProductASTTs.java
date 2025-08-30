package AST;

import AST.*;
import AST.Expressions.*;
import java.util.List;

public class AddProductASTTs {
    public static final List<ASTNode> nodes = List.of(
            new ClassDeclaration(
                    null,
                    "AddProduct",
                    null
            ) {
                {
                    // product = { id:0, name:'', image:'', description:'' };
                    addMember(new ClassMember(new PropertyDeclaration(
                            null,
                            new Property("product", null),
                            new RawCode("{ id:0, name:'', image:'', description:'' }"),
                            null
                    )));

                    // isEdit = false;
                    addMember(new ClassMember(new PropertyDeclaration(
                            null,
                            new Property("isEdit", null),
                            new RawCode("false"),
                            null
                    )));

                    // constructor(service, router) { this.service = service; this.router = router; }
                    ParameterList ctorParams = new ParameterList();
                    ctorParams.addParameter(new Parameter("service", null));
                    ctorParams.addParameter(new Parameter("router", null));

                    Block ctorBlock = new Block();
                    ctorBlock.addStatement(new Statement(new RawCode("this.service = service;")));
                    ctorBlock.addStatement(new Statement(new RawCode("this.router = router;")));

                    addMember(new ClassMember(new ConstructorDeclaration(
                            ctorParams,
                            ctorBlock
                    )));

                    // init(id)
                    Block initBlock = new Block();
                    initBlock.addStatement(new Statement(new RawCode("if (id) {")));
                    initBlock.addStatement(new Statement(new RawCode("  const existing = this.service.getProductById(id);")));
                    initBlock.addStatement(new Statement(new RawCode("  if (existing) { this.product = { ...existing }; this.isEdit = true; }")));
                    initBlock.addStatement(new Statement(new RawCode("}")));

                    addMember(new ClassMember(new MethodDeclaration(
                            "init",
                            null,
                            new ParameterList() {{ addParameter(new Parameter("id", null)); }},
                            null,
                            initBlock,
                            false,
                            false
                    )));

                    // save()
                    Block saveBlock = new Block();
                    saveBlock.addStatement(new Statement(new RawCode(
                            "if (this.isEdit) {\n" +
                                    "    this.service.updateProduct(this.product);\n" +
                                    "} else {\n" +
                                    "    // توليد id جديد\n" +
                                    "    this.product.id = this.service.getNextProductId();\n" +
                                    "    this.service.addProduct(this.product);\n" +
                                    "}\n" +
                                    "// بعد الحفظ، إعادة التوجيه إلى صفحة الليست\n" +
                                    "window.location.href = 'product-list.html';"
                    )));

                    addMember(new ClassMember(new MethodDeclaration(
                            "save",
                            null,
                            new ParameterList(),
                            null,
                            saveBlock,
                            false,
                            false
                    )));
                }
            }
    );
}