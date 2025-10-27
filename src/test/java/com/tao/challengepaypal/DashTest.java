package com.tao.challengepaypal;

import com.tao.challengepaypal.application.port.in.DashOrderUseCase;
import com.tao.challengepaypal.application.service.DashOrderService;
import com.tao.challengepaypal.model.dto.DashEntityDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DashTest {

    private DashOrderUseCase dashOrderUseCase;

    @BeforeEach
    public void init() {
        this.dashOrderUseCase = new DashOrderService();
    }

    @Test
    public void validateTest() {
        var returnValue = dashOrderUseCase.dashReturnValue(DashEntityDTO.builder()
                        .dashIn("5F3Z-2e-9-w")
                        .key(4)
                .build());
        Assertions.assertEquals(returnValue, "5F3Z-2E9W");

    }

    @Test
    public void validateSecondTest() {
        var returnValue = dashOrderUseCase.dashReturnValue(DashEntityDTO.builder()
                .dashIn("2-5g-3-J")
                .key(2)
                .build());
        Assertions.assertEquals(returnValue, "2-5G-3J");

    }
}
