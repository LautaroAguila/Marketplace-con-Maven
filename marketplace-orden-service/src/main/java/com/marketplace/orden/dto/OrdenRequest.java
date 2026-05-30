package com.marketplace.orden.dto;

import java.util.List;

public class OrdenRequest {
    private Long clienteId;
    private List<OrdenItemRequest> items;

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public List<OrdenItemRequest> getItems() { return items; }
    public void setItems(List<OrdenItemRequest> items) { this.items = items; }
}
