package com.example.demo.k8stest.repository;

import com.example.demo.k8stest.entity.DeploymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface DeploymentRepository  extends JpaRepository<DeploymentEntity, Long> {


   DeploymentEntity findByNameAndNamespace(String name, String namespace);
}
