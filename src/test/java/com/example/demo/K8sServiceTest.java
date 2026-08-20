package com.example.demo;

import com.example.demo.k8stest.dto.request.K8sRequestDto;
import com.example.demo.k8stest.entity.DeploymentEntity;
import com.example.demo.k8stest.repository.DeploymentRepository;
import com.example.demo.k8stest.service.K8sService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class K8sServiceTest {
    @Mock
    private DeploymentRepository deploymentRepository;

    @InjectMocks
    K8sService k8sService;


    //given
    //
    //중복된 Deployment가 이미 존재한다고 가정
    //
    //when
    //
    //getK8sResponseDto() 호출
    //
    //then
    //
    //RuntimeException 발생
    @Test
    void exist_deployment_error()throws RuntimeException{



        K8sRequestDto request = K8sRequestDto.builder()
                .name("nginx")
                .namespace("default")
                .build();

        when(k8sService.getK8sResponseDto(request)).thenReturn(null);


    }







}

