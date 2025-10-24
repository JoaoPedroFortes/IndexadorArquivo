package com.fortes.archive.service.parser;


import com.fortes.archive.entity.enums.MediaTypeEnum;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ArquivoParserFactory {

    private final Map<String, ArquivoParserStrategy> strategies;

    public ArquivoParserFactory(List<ArquivoParserStrategy> strategies) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(
                        s -> s.getClass().getSimpleName().toLowerCase(),
                        Function.identity()
                ));
    }

    public ArquivoParserStrategy getParser(String extensao) {
        if (MediaTypeEnum.APPLICATION_PDF.getExtensao().equalsIgnoreCase(extensao)) {
            return strategies.get("arquivoparserpdfbox");
        }
        return strategies.get("arquivoparseropenai");
    }
}