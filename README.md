# Despachador de Pedidos

## Descripción

Este proyecto simula el sistema de pedidos de una plaza de comidas, donde los clientes realizan pedidos que se encolan y los servicios de comida atienden los pedidos según su tipo. El sistema implementa una entrada tipo **FIFO** (cola de pedidos) y una salida tipo **LIFO** (pila por servicio).

## Funcionamiento

- **Llegada de clientes:**  
  Cada cliente realiza un pedido y este se agrega a una cola compartida. La llegada de cada cliente se simula con un intervalo aleatorio entre **500ms y 1000ms**.

- **Atención de servicios:**  
  Hay tres servicios de comida (pizza, helado, café). Cada servicio revisa la cola de pedidos y, si el pedido corresponde a su menú, lo toma, lo procesa y lo coloca en su propia pila. El procesamiento de cada pedido se simula con un intervalo aleatorio entre **700ms y 1200ms**.

- **Estado de los pedidos:**  
  El estado de los pedidos se imprime cada vez que un cliente llega o un pedido es atendido, mostrando si ya fue servido o no.

## Estructura del código

- **Pedido:** Clase que representa un pedido con cliente, tipo de pedido y estado (servido o no).
- **Cola de pedidos:** Implementada con `ConcurrentLinkedQueue` para simular la entrada FIFO.
- **Pilas de servicios:** Un `Stack` por cada tipo de servicio para simular la salida LIFO.
- **Hilos:** Un hilo para la llegada de clientes y un hilo por cada servicio de comida.

