package AST;

import CodeGen.GenChunk;
import CodeGen.GenCtx;
import CodeGen.JsEmit;

import java.util.stream.Collectors;

public class ParameterList implements ASTNode {
    private java.util.List<Parameter> parameters = new java.util.ArrayList<>();
    public void addParameter(Parameter p){ parameters.add(p); }
    public java.util.List<Parameter> getParameters(){ return parameters; }

    @Override public String toString(){ return "\nParameterList{\nparameters=" + parameters + "\n}"; }

    @Override
    public GenChunk generate(GenCtx ctx) {
        String list = parameters.stream().map(Parameter::getName).collect(Collectors.joining(", "));
        return new GenChunk("", list, "");
    }
}
