package com.example.springbatch.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BatchRequest {

    private String inputFile;
    private String outputFile;
}