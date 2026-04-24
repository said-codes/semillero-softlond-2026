
package org.saidcodes.poo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RepositorioPedidosMemoria implements RepositorioPedidos {
    private final List<Pedido> data = new ArrayList<>();

    @Override
    public void guardar(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido obligatorio");
        }
        data.add(pedido);
    }

    public List<Pedido> getData() {
        return Collections.unmodifiableList(data);
    }
}
