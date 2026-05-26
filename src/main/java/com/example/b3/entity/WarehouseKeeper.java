package com.example.b3.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "warehouse_keeper")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseKeeper {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String staffCode;
}
