package com.tao.challengepaypal.adapter.in.rest;

import com.tao.challengepaypal.application.port.in.DashOrderUseCase;
import com.tao.challengepaypal.model.dto.DashEntityDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/dash")
@RequiredArgsConstructor
public class DashController {

    private final DashOrderUseCase dashOrderUseCase;

    @PostMapping
    public String DashReturn(@RequestBody DashEntityDTO dashEntityDTO) {
        return dashOrderUseCase.dashReturnValue(dashEntityDTO);
    }
}
