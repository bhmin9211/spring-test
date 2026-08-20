package com.example.demo.k8stest.controller;

import com.example.demo.k8stest.dto.request.K8sRequestDto;
import com.example.demo.k8stest.dto.response.K8sResponseDto;
import com.example.demo.k8stest.service.K8sService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class K8sController {

    private  final  K8sService k8sService;


    @PostMapping("/api/deployment")
    public ResponseEntity<K8sResponseDto> getK8sResponseDto(@RequestBody K8sRequestDto k8sRequestDto) {
        return  ResponseEntity.ok(k8sService.getK8sResponseDto(k8sRequestDto));
    }

}
