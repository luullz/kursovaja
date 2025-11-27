package com.app.repo;

import com.app.model.Estate;
import com.app.model.enums.EstateCondition;
import com.app.model.enums.EstateStatus;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstateRepo extends JpaRepository<Estate, Long> {
    List<Estate> findAllByCondition(EstateCondition condition, Sort sort);

    List<Estate> findAllByNameContainingAndAddressContainingAndStatus(String name, String address, EstateStatus status, Sort sort);

    List<Estate> findAllByNameContainingAndAddressContainingAndStatusAndCondition(String name, String address, EstateStatus status, EstateCondition condition, Sort sort);

    List<Estate> findAllByCondition(EstateCondition condition);
}
