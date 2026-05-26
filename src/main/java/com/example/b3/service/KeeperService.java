package com.example.b3.service;

import com.example.b3.dto.KeeperRequest;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KeeperService {
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    public WarehouseKeeper createKeeper(KeeperRequest request) {
        WarehouseKeeper k = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();
        return warehouseKeeperRepository.save(k);
    }
}
