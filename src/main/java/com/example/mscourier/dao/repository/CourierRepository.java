package com.example.mscourier.dao.repository;
import com.example.mscourier.dao.entity.CourierEntity;
import com.example.mscourier.enums.CourierStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourierRepository extends JpaRepository<CourierEntity, Long>,
        JpaSpecificationExecutor<CourierEntity> {

    List<CourierEntity> findAllByStatus(CourierStatus status);

    Optional<CourierEntity> findFirstByStatus(CourierStatus status);
}
