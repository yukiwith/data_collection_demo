package org.example.data_collection_demo.repository;

import org.example.data_collection_demo.entity.QdpProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QdpProductRepository extends JpaRepository<QdpProductEntity, Integer> {
}
