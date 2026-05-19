package main;

public class VisitorDiagnostico implements Visitor {

    @Override
    public String visit(Notebook notebook) {
        return "Diagnóstico do notebook realizado.";
    }

    @Override
    public String visit(Celular celular) {
        return "Diagnóstico do celular realizado.";
    }

    @Override
    public String visit(Tablet tablet) {
        return "Diagnóstico do tablet realizado.";
    }
}
