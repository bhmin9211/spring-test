package com.example.demo.k8stest.service;


import com.example.demo.k8stest.dto.request.K8sRequestDto;
import com.example.demo.k8stest.dto.response.K8sResponseDto;
import com.example.demo.k8stest.entity.DeploymentEntity;
import com.example.demo.k8stest.repository.DeploymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class K8sService {

    private final DeploymentRepository deploymentRepoistory;

    public K8sResponseDto getK8sResponseDto(K8sRequestDto k8sRequestDto) {
        DeploymentEntity byNameAndNamespace = deploymentRepoistory.findByNameAndNamespace(k8sRequestDto.getName(), k8sRequestDto.getNamespace());
        if (byNameAndNamespace != null)
            K8sResponseDto.builder().name(k8sRequestDto.getName()).namespace(k8sRequestDto.getNamespace()).build();
        else {
            log.info("K8sResponseDto is null");
        }
        return null;
    }


}
