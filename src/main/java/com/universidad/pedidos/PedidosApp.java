package com.universidad.pedidos;

import com.universidad.pedidos.modelo.Pedido;
import com.universidad.pedidos.observer.GestorPedidosService;
import com.universidad.pedidos.strategy.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApp implements CommandLineRunner {

    @Autowired
    private GestorPedidosService gestor;

    @Autowired
    private CarritoService carrito;

    public static void main(String[] args) {
        SpringApplication.run(PedidosApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("===== INICIO PRUEBA OBSERVER =====");

        Pedido pedido = new Pedido("P-002", "Producto-X", 2, 100000.0, true);

        // 🔥 OBSERVER
        gestor.confirmarPedido(pedido);
        gestor.cancelarPedido(pedido);

        System.out.println("\n===== INICIO PRUEBA STRATEGY =====");

        double subtotal = 100000.0;

        // 🔥 STRATEGY 1
        carrito.activarDescuento("VIP");
        carrito.calcularTotal(subtotal);

        // 🔥 STRATEGY 2
        carrito.activarDescuento("Temporada");
        carrito.calcularTotal(subtotal);

        // 🔥 STRATEGY 3
        carrito.activarDescuento("Cupon");
        carrito.calcularTotal(subtotal);

        System.out.println("\n===== FIN DE PRUEBAS =====");
    }
}
