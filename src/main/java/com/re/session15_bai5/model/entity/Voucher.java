package com.re.session15_bai5.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "vouchers")
@Getter @Setter
public class Voucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    private double discount;

    private int quantity;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime expiredAt;

    @Version
    private Long version;
}