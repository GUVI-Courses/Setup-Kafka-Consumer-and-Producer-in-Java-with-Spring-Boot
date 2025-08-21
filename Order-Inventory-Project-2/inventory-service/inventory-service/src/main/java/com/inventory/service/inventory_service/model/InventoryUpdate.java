package com.inventory.service.inventory_service.model;

public class InventoryUpdate {
    private String orderId;
    private String productId;
    private boolean inStock;

    public InventoryUpdate() {}

    public InventoryUpdate(String orderId, String productId, boolean inStock) {
        this.orderId = orderId;
        this.productId = productId;
        this.inStock = inStock;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }
}
