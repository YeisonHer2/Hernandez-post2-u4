package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorCredito extends ValidadorPedido {

    public boolean validar(Pedido pedido) {
        if (!pedido.isCreditoOk()) return false;
        return delegar(pedido);
    }
}
