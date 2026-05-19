package main;

public class Celular implements Dispositivo {

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}
