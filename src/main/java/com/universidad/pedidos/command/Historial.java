package com.universidad.pedidos.command;

import java.util.Stack;

public class Historial {

    private Stack<Interface> historial = new Stack<>();

    public void ejecutar(Interface c) {
        c.execute();
        historial.push(c);
    }

    public void deshacer() {
        if (!historial.isEmpty()) {
            historial.pop().undo();
        }
    }
}
