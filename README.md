# Order Management System (OMS) — aplicación de SOLID

Proyecto académico de Calidad de Software (Semana 11). El OMS procesa pedidos, calcula descuentos, registra pagos inmediatos o diferidos, genera facturas, envía confirmaciones por correo y permite consultar pedidos guardados en memoria.

## Arquitectura refactorizada

`Main` ensambla las dependencias y las entrega a `OrderService`. El servicio coordina el flujo y delega cada tarea:

| Componente | Responsabilidad |
|---|---|
| `Order` | Mantener los datos del pedido y validar sus valores básicos. |
| `OrderService` | Coordinar descuentos, pago, almacenamiento, factura y confirmación. |
| `DiscountCalculator` | Seleccionar una `DiscountPolicy` compatible y calcular el total final. |
| `RegularDiscountPolicy`, `PremiumDiscountPolicy`, `VipDiscountPolicy` | Aplicar descuentos de 5 %, 10 % y 20 %, respectivamente. |
| `Payment`, `CreditCardPayment`, `DeferredPayment` | Definir y ejecutar modalidades que informan el importe cobrado inmediatamente. |
| `InvoiceGenerator` | Formatear e imprimir la factura. |
| `OrderNotifier`, `EmailSender`, `EmailNotification` | Enviar una confirmación usando el contrato específico de correo. |
| `OrderRepository` | Abstraer las operaciones de guardar y buscar pedidos. |
| `MemoryOrderRepository`, `ListOrderRepository` | Proveer implementaciones en memoria basadas en mapa y lista. |

### Principios SOLID aplicados

| Principio | Cambio realizado | Beneficio |
|---|---|---|
| **SRP** — responsabilidad única | Se separó la generación de facturas (`InvoiceGenerator`) y las confirmaciones (`OrderNotifier`) de la coordinación del flujo. | Cada componente tiene responsabilidades más acotadas y cambios más localizados. |
| **OCP** — abierto/cerrado | `DiscountCalculator` delega a políticas extensibles mediante `DiscountPolicy`; VIP está implementado como una política del 20 %. | Se pueden incorporar reglas de descuento sin agregar condiciones al calculador. |
| **LSP** — sustitución de Liskov | `Payment` valida un contrato común: para un importe positivo, cada modalidad devuelve un cobro inmediato entre cero y el importe. | El servicio usa las modalidades polimórficamente, sin tratar `DeferredPayment` con `instanceof`. |
| **ISP** — segregación de interfaces | El envío de email usa `EmailSender`, en lugar de exigir que todos los notificadores implementen email, SMS y push. | Las implementaciones solo dependen de la capacidad que necesitan. |
| **DIP** — inversión de dependencias | `OrderService` recibe `OrderRepository` por constructor. `Main` elige `MemoryOrderRepository`; también existe `ListOrderRepository`. | La lógica del servicio no queda ligada a una estrategia de almacenamiento concreta. |

## Flujo y ejemplo

Para un pedido regular de `10000` centavos, la política regular descuenta el 5 % (`500` centavos) y deja un total de `9500`. La tarjeta cobra `9500` inmediatamente. El pago diferido registra un cobro inmediato de `0` centavos. Para un pedido VIP de `10000`, el 20 % de descuento deja `8000` centavos.

Al procesar un pedido, `OrderService` calcula el importe, solicita el pago, guarda el pedido mediante el repositorio inyectado, genera la factura y envía la confirmación. Después se puede consultar con `findOrder(id)`. El almacenamiento implementado es en memoria; no es una base de datos persistente.

## Compilar, ejecutar y probar

Requisitos: JDK 8 o superior. No se requieren Maven, Gradle, JUnit ni dependencias externas. Desde la raíz del proyecto, crea la carpeta `out` si aún no existe y ejecuta:

```sh
mkdir out
javac -d out -sourcepath src src/Main.java
java -cp out Main
javac -cp out -d out -sourcepath src test/OrderManagementTest.java
java -cp out OrderManagementTest
```

La aplicación de ejemplo debe mostrar una factura y confirmación para cada pedido:

```text
INVOICE A01 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: A01
INVOICE A02 | total cents=18000 | collected cents=0
EMAIL: Order confirmed: A02
```

`OrderManagementTest` conserva las ocho verificaciones funcionales originales: descuentos regular, premium y nulo; pagos inmediato y diferido; almacenamiento de ambos pedidos y consulta de un identificador desconocido. Incluye además siete escenarios: descuento y pago VIP, política de descuento personalizada, generación separada de factura, validación del contrato de pago, envío por el contrato de email y sustitución del repositorio por `ListOrderRepository`. En total, se esperan **15 comprobaciones aprobadas** (`Passed: 15`).

Las pruebas validan comportamientos; por sí solas no certifican el cumplimiento de SOLID. Para más detalle sobre configuración, ejecución y flujo de Git, consulta [GUIA_EJECUCION.md](./GUIA_EJECUCION.md).
