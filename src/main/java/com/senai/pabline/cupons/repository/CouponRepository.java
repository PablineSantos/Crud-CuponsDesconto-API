package com.senai.pabline.cupons;

import com.senai.pabline.cupons.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuponRepository extends JpaRepository<Coupon,Long> {

}
