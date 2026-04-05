package com.universidad.pedidos;

import com.universidad.pedidos.command.*;
import com.universidad.pedidos.cor.*;
import com.universidad.pedidos.modelo.Pedido;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApp implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(PedidosApp.class, args);
    }

    @Override
    public void run(String... args) {

        // 🔗 Crear cadena de validación
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setNext(new ValidadorMonto())
              .setNext(new ValidadorCredito());

        // 📦 Crear pedido
        Pedido p1 = new Pedido("P-001", "PROD-A", 3, 45000.0, true);

        System.out.println("Validando pedido...");
        boolean valido = cadena.validar(p1);

        System.out.println("Resultado: " + valido);

        if (valido) {

            // ⚙️ Ejecutar comandos
            Historial historial = new Historial();

            historial.ejecutar(new Confirmar(p1));
            historial.ejecutar(new Descuento(p1, 10));

            System.out.println("Estado actual: " + p1);

            // 🔄 Deshacer última acción
            historial.deshacer();

            System.out.println("Después de undo: " + p1);
        }
    }
}

