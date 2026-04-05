# Sistema de Pedidos - Observer + Strategy

## Descripción

Este proyecto implementa los patrones de diseño **Observer** y **Strategy** en un sistema de pedidos usando Spring Boot.

---

##  Patrón Observer (Spring Events)

Cuando cambia el estado de un pedido, se generan eventos que notifican automáticamente a diferentes módulos sin acoplamiento directo.

###  Publicador
- `GestorPedidosService`
    - Publica eventos:
        - PedidoConfirmadoEvent
        - PedidoCanceladoEvent

###  Suscriptores
- `EmailNotifier`
- `InventarioUpdater`
- `AuditoriaLogger`

###  Flujo
1. Se confirma o cancela un pedido
2. Se publica un evento
3. Los suscriptores reaccionan automáticamente

---

##  Patrón Strategy (Descuentos)

El cálculo de descuentos se delega a estrategias intercambiables en tiempo de ejecución.

### ? Estrategias disponibles
- DescuentoTemporada (20%)
- DescuentoVIP (30%)
- DescuentoCupon ($15.000)

### ️ Contexto
- `CarritoService`
    - Permite cambiar la estrategia activa dinámicamente

---

## ️ Ejecución

```bash
mvn spring-boot:run

![Evidencia](CapturaPrueba.png)
