package main;

public interface Visitor {
    String visit(Notebook notebook);

    String visit(Celular celular);

    String visit(Tablet tablet);
}