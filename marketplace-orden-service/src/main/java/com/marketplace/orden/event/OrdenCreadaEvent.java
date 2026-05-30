package com.marketplace.orden.event;

public class OrdenCreadaEvent {
    private Long ordenId;
    private Long clienteId;

    public OrdenCreadaEvent() {}

    public OrdenCreadaEvent(Long ordenId, Long clienteId) {
        this.ordenId = ordenId;
        this.clienteId = clienteId;
    }

    public Long getOrdenId() { return ordenId; }
    public void setOrdenId(Long ordenId) { this.ordenId = ordenId; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
}
