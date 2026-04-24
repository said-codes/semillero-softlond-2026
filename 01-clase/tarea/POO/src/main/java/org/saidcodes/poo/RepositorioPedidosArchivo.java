

package org.saidcodes.poo;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class RepositorioPedidosArchivo implements RepositorioPedidos {
    private final Path archivo;

    public RepositorioPedidosArchivo(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("La ruta del archivo es obligatoria");
        }
        this.archivo = archivo;
    }

    @Override
    public void guardar(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido obligatorio");
        }

        try {
            Path directorio = archivo.getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }
            Files.writeString(
                archivo,
                serializar(pedido) + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new IllegalStateException("No fue posible guardar el pedido en archivo", e);
        }
    }

    private String serializar(Pedido pedido) {
        String items = pedido.getItems().stream()
            .map(item -> "{\"producto\":\"" + item.getProducto().nombre() + "\",\"cantidad\":" + item.getCantidad() + "}")
            .reduce((a, b) -> a + "," + b)
            .orElse("");

        return "{"
            + "\"codigo\":\"" + pedido.getCodigo() + "\","
            + "\"cliente\":\"" + pedido.getCliente().getNombre() + "\","
            + "\"tipoCliente\":\"" + pedido.getCliente().tipoCliente() + "\","
            + "\"fecha\":\"" + pedido.getFecha() + "\","
            + "\"subtotal\":\"" + pedido.calcularSubtotal() + "\","
            + "\"total\":\"" + pedido.calcularTotal() + "\","
            + "\"items\":[" + items + "]"
            + "}";
    }

    public Path getArchivo() {
        return archivo;
    }

    public List<String> leerLineas() {
        try {
            if (Files.notExists(archivo)) {
                return List.of();
            }
            return Files.readAllLines(archivo);
        } catch (IOException e) {
            throw new IllegalStateException("No fue posible leer el archivo", e);
        }
    }
}
