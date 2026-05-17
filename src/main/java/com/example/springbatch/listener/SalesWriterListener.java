package com.example.springbatch.listener;

import com.example.springbatch.dto.SalesDTO;
import org.springframework.batch.core.ItemWriteListener;
import org.springframework.batch.item.Chunk;
import org.springframework.stereotype.Component;

@Component
public class SalesWriterListener implements ItemWriteListener<SalesDTO> {

    @Override
    public void beforeWrite(Chunk<? extends SalesDTO> items) {
        System.out.println("Before writing items: " + items.size());
    }

    @Override
    public void afterWrite(Chunk<? extends SalesDTO> items) {
        System.out.println("After writing items: " + items.size());
    }

    @Override
    public void onWriteError(Exception exception, Chunk<? extends SalesDTO> items) {
        System.out.println("Error while writing items: " + exception.getMessage());
    }
}