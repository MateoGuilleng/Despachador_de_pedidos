import java.util.*;
import java.util.concurrent.*;

class Pedido {
    String cliente;
    String pedido;
    boolean servido = false;

    Pedido(String cliente, String pedido) {
        this.cliente = cliente;
        this.pedido = pedido;
    }

    @Override
    public String toString() {
        return "Cliente " + cliente + ", pedido " + pedido + (servido ? ", servido." : ".");
    }
}

public class Main {
    static Queue<Pedido> colaPedidos = new ConcurrentLinkedQueue<>();
    static Map<String, Stack<Pedido>> pilasServicio = new ConcurrentHashMap<>();
    static List<Pedido> estadoPedidos = Collections.synchronizedList(new ArrayList<>());
    static String[] servicios = {"pizza", "helado", "cafe"};
    static Pedido[] pedidos = {
            new Pedido("c1", "pizza"),
            new Pedido("c2", "cafe"),
            new Pedido("c3", "helado"),
            new Pedido("c4", "helado"),
            new Pedido("c5", "cafe"),
            new Pedido("c6", "pizza")
    };

    public static void main(String[] args) throws InterruptedException {
        for (String s : servicios) pilasServicio.put(s, new Stack<>());

        Thread llegadaClientes = new Thread(() -> {
            for (Pedido p : pedidos) {
                try {
                    Thread.sleep(500 + new Random().nextInt(501));
                } catch (InterruptedException e) { }
                colaPedidos.add(p);
                estadoPedidos.add(p);
                imprimirEstado();
            }
        });

        List<Thread> hilosServicios = new ArrayList<>();
        for (String servicio : servicios) {
            Thread t = new Thread(() -> {
                while (true) {
                    Pedido p = colaPedidos.peek();
                    if (p == null) break;
                    if (p.pedido.equals(servicio)) {
                        colaPedidos.poll();
                        try {
                            Thread.sleep(700 + new Random().nextInt(501));
                        } catch (InterruptedException e) { }
                        p.servido = true;
                        pilasServicio.get(servicio).push(p);
                        imprimirEstado();
                    } else {
                        try { Thread.sleep(100); } catch (InterruptedException e) { }
                    }
                }
            });
            hilosServicios.add(t);
        }

        llegadaClientes.start();
        llegadaClientes.join();

        for (Thread t : hilosServicios) t.start();
        for (Thread t : hilosServicios) t.join();

        System.out.println("\nTodos los pedidos han sido atendidos.");
        imprimirEstado();
    }

    static void imprimirEstado() {
        System.out.println("\nEstado actual de los pedidos:");
        for (Pedido p : estadoPedidos) {
            System.out.println(p);
        }
        System.out.println("----------------------------------------");
    }
}