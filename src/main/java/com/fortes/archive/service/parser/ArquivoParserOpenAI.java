package com.fortes.archive.service.parser;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
@Qualifier("Open AI")
public class ArquivoParserOpenAI implements ArquivoParserStrategy {

    public String parse(File file) throws Exception {
        return null;
    }
}
