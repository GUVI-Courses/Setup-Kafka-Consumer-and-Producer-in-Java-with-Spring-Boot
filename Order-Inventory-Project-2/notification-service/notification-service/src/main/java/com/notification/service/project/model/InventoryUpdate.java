package com.notification.service.project.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryUpdate {
    private String OrderId;
    private String ProductId;
    private boolean inStock;
}
