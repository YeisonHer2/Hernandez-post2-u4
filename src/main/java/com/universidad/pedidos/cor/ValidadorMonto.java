package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorMonto extends ValidadorPedido {

    private static final double MINIMO = 5000;

    public boolean validar(Pedido pedido) {
        if (pedido.getTotal() < MINIMO) return false;
        return delegar(pedido);
    }
}
