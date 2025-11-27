package com.app.repo;

import com.app.model.Ordering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderingRepo extends JpaRepository<Ordering, Long> {
}
