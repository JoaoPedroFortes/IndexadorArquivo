package com.fortes.archive.service.parser;

import org.springframework.stereotype.Service;

import java.io.File;

@Service
public interface ArquivoParserStrategy {

     String parse(File file) throws Exception;
}
