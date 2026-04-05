package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class Descuento implements Interface {

    private Pedido pedido;
    private double porcentaje;
    private double totalAnterior;

    public Descuento(Pedido pedido, double porcentaje) {
        this.pedido = pedido;
        this.porcentaje = porcentaje;
    }

    public void execute() {
        totalAnterior = pedido.getTotal();
        pedido.setTotal(totalAnterior * (1 - porcentaje / 100));
    }

    public void undo() {
        pedido.setTotal(totalAnterior);
    }
}
