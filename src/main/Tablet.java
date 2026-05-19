package main;

public class Tablet implements Dispositivo {

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}
