# Sistema de Procesamiento de Pedidos

Este proyecto implementa un sistema básico de procesamiento de pedidos utilizando patrones de diseño de comportamiento en Java con Spring Boot.

##  Patrones implementados

### Chain of Responsibility
Se implementa una cadena de validación para los pedidos:

- Validación de stock
- Validación de monto mínimo
- Validación de crédito

Cada validador decide si el pedido continúa o se rechaza.

### ️ Command
Las acciones sobre el pedido se encapsulan como comandos:

- Confirmar pedido
- Aplicar descuento

###  Undo
Se implementa un historial de comandos que permite deshacer la última acción ejecutada.

---

##  Ejecución del proyecto

1. Clonar el repositorio
2. Abrir en NetBeans
3. Ejecutar la clase principal:


![Ejecución del programa](prueba4.png)
