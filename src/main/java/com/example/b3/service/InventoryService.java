package com.example.b3.service;

import com.example.b3.dto.InventoryRequest;
import com.example.b3.entity.Product;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.repository.ProductRepository;
import com.example.b3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public void importStock(InventoryRequest request) {
        checkKeeper(request.getKeeperId());

        Optional<Product> optionalProduct = productRepository.findBySku(request.getSku());
        if (optionalProduct.isEmpty()) {
            throw new IllegalArgumentException("Không tìm thấy mã SKU");
        }

        productRepository.increaseQuantity(request.getSku(), request.getQuantity());
    }

    @Transactional
    public void exportStock(InventoryRequest request) {
        checkKeeper(request.getKeeperId());

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        int updated = productRepository.decreaseQuantity(request.getSku(), request.getQuantity());
        if (updated == 0) {
            throw new IllegalStateException("Lỗi khi cập nhật số lượng (có thể do lỗi cấu hình SQL)");
        }
    }

    public List<Product> getLowStock() {
        return productRepository.findProductsWithLowStock();
    }

    private void checkKeeper(Long keeperId) {
        warehouseKeeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã nhân viên kho"));
    }
}
