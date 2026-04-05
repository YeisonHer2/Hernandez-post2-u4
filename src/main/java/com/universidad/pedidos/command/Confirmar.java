package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class Confirmar implements Interface{

    private Pedido pedido;
    private String estadoAnterior;

    public Confirmar(Pedido pedido) {
        this.pedido = pedido;
    }

    public void execute() {
        estadoAnterior = pedido.getEstado();
        pedido.setEstado("CONFIRMADO");
    }

    public void undo() {
        pedido.setEstado(estadoAnterior);
    }
}
