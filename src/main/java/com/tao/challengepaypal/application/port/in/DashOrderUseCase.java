package com.tao.challengepaypal.application.port.in;

import com.tao.challengepaypal.model.dto.DashEntityDTO;

public interface DashOrderUseCase {
    public String dashReturnValue(DashEntityDTO dashEntityDTO);
}
