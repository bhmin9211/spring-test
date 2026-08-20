package com.example.demo.k8stest.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class K8sResponseDto {
    Long id;
    String name;
    String namespace;
    String status;

}
