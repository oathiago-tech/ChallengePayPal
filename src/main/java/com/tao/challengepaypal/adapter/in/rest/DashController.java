package com.tao.challengepaypal.adapter.in.rest;

import com.tao.challengepaypal.model.dto.DashEntityDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/dash")
public class DashController {

    @PostMapping
    public String DashReturn(@RequestBody DashEntityDTO dashEntityDTO) {
        return "Dash Return";
    }
}
