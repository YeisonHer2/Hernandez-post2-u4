package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorStock extends ValidadorPedido {

    private static final int STOCK_DISPONIBLE = 10;

    public boolean validar(Pedido pedido) {
        if (pedido.getCantidad() > STOCK_DISPONIBLE) return false;
        return delegar(pedido);
    }
}

