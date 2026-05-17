package com.example.springbatch.processor;

import com.example.springbatch.dto.SalesDTO;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class SalesProcessor implements ItemProcessor<SalesDTO, SalesDTO> {

    @Override
    public SalesDTO process(SalesDTO item) {
        // Example processing logic
        if (item.getCountry() != null) {
            item.setCountry(item.getCountry().toUpperCase());
        }

        return item;
    }
}