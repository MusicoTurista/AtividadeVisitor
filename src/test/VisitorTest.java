package test;

import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VisitorTest {

    @Test
    public void deveRealizarDiagnosticoNoNotebook() {

        Notebook notebook = new Notebook();

        assertEquals("Diagnóstico do notebook realizado.", notebook.accept(new VisitorDiagnostico()));
    }

    @Test
    public void deveRealizarDiagnosticoNoCelular() {

        Celular celular = new Celular();

        assertEquals("Diagnóstico do celular realizado.", celular.accept(new VisitorDiagnostico()));
    }

    @Test
    public void deveRealizarDiagnosticoNoTablet() {

        Tablet tablet = new Tablet();

        assertEquals("Diagnóstico do tablet realizado.", tablet.accept(new VisitorDiagnostico()));
    }

    @Test
    public void deveCalcularConsumoDoNotebook() {

        Notebook notebook = new Notebook();

        assertEquals("Notebook consome 120W.", notebook.accept(new VisitorConsumoEnergia()));
    }

    @Test
    public void deveCalcularConsumoDoCelular() {

        Celular celular = new Celular();

        assertEquals("Celular consome 15W.", celular.accept(new VisitorConsumoEnergia()));
    }

    @Test
    public void deveCalcularConsumoDoTablet() {

        Tablet tablet = new Tablet();

        assertEquals("Tablet consome 25W.", tablet.accept(new VisitorConsumoEnergia()));
    }
}