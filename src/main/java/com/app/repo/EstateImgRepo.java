package com.app.repo;

import com.app.model.EstateImg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstateImgRepo extends JpaRepository<EstateImg, Long> {
}
