package com.marketplace.bff.dto;

import java.util.List;

public class BffOrdenRequest {
    private Long clienteId;
    private List<BffOrdenItemRequest> items;

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public List<BffOrdenItemRequest> getItems() { return items; }
    public void setItems(List<BffOrdenItemRequest> items) { this.items = items; }
}
