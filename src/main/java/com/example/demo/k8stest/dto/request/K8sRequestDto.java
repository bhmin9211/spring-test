package com.example.demo.k8stest.dto.request;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class K8sRequestDto {
    String name;
    String namespace;
}
