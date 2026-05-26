package com.example.b3.controller;

import com.example.b3.dto.InventoryRequest;
import com.example.b3.entity.Product;
import com.example.b3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importStock(@RequestBody InventoryRequest request) {
        inventoryService.importStock(request);
        return "Import thành công";
    }

    @PostMapping("/export")
    public String exportStock(@RequestBody InventoryRequest request) {
        inventoryService.exportStock(request);
        return "Export thành công";
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStock() {
        return inventoryService.getLowStock();
    }
}
