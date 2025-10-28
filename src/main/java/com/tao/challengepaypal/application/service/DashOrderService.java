package com.tao.challengepaypal.application.service;

import com.tao.challengepaypal.application.port.in.DashOrderUseCase;
import com.tao.challengepaypal.model.dto.DashEntityDTO;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DashOrderService implements DashOrderUseCase {

    @Override
    public String dashReturnValue(DashEntityDTO dashEntityDTO) {

        int index = dashEntityDTO.getDashIn().indexOf('-');

        StringBuilder builder = new StringBuilder();
        builder.append(dashEntityDTO.getDashIn().substring(0, index));
        builder.append("-");

        String replaced = dashEntityDTO.getDashIn().replace("-", "");
        while (index < replaced.length()) {
            if (replaced.length() - index < dashEntityDTO.getKey()) {
                builder.append(replaced.substring(index, replaced.length()));
            } else {
                builder.append(replaced.substring(index, index + dashEntityDTO.getKey()));
            }
            builder.append("-");
            index += dashEntityDTO.getKey();
        }
        return builder.toString().substring(0, builder.length() -1).toUpperCase();
    }
}
