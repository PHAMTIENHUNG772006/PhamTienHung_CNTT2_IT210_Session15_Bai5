package com.re.session15_bai5.service;

import com.re.session15_bai5.model.entity.Status;
import com.re.session15_bai5.model.entity.User;
import com.re.session15_bai5.model.entity.UserVoucher;
import com.re.session15_bai5.model.entity.Voucher;
import com.re.session15_bai5.repository.UserVoucherRepository;
import com.re.session15_bai5.repository.VoucherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {

    @Autowired
    private VoucherRepository voucherRepository;

    @Autowired
    private UserVoucherRepository userVoucherRepository;

    @Transactional
    public void applyVoucher(Long userId, String code) {

        Voucher voucher = voucherRepository
                .findByCodeForUpdate(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));


        if (voucher.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Voucher không hoạt động");
        }


        if (voucher.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn");
        }

        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Voucher đã hết lượt");
        }


        boolean used = userVoucherRepository
                .existsByUserIdAndVoucherId(userId, voucher.getId());

        if (used) {
            throw new RuntimeException("Bạn đã sử dụng voucher này rồi");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);


        UserVoucher uv = new UserVoucher();
        uv.setUser(new User(userId));
        uv.setVoucher(voucher);
        uv.setUsedAt(LocalDateTime.now());

        userVoucherRepository.save(uv);
    }
}