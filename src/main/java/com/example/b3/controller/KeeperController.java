package com.example.b3.controller;

import com.example.b3.dto.KeeperRequest;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.service.KeeperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class KeeperController {
    private final KeeperService keeperService;

    @PostMapping
    public WarehouseKeeper createKeeper(@RequestBody KeeperRequest request) {
        return keeperService.createKeeper(request);
    }
}
