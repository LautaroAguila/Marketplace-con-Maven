package com.marketplace.orden.dto;

public class OrdenResponse {
    private Long ordenId;
    private Long clienteId;
    private String estado;

    public OrdenResponse() {}
    public OrdenResponse(Long ordenId, Long clienteId, String estado) {
        this.ordenId = ordenId;
        this.clienteId = clienteId;
        this.estado = estado;
    }

    public Long getOrdenId() { return ordenId; }
    public void setOrdenId(Long ordenId) { this.ordenId = ordenId; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
