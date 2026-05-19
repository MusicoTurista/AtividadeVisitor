package main;

public class VisitorConsumoEnergia implements Visitor {

    @Override
    public String visit(Notebook notebook) {
        return "Notebook consome 120W.";
    }

    @Override
    public String visit(Celular celular) {
        return "Celular consome 15W.";
    }

    @Override
    public String visit(Tablet tablet) {
        return "Tablet consome 25W.";
    }
}
