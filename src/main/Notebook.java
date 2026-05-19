package main;

public class Notebook implements Dispositivo {

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}
