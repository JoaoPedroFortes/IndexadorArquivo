package com.fortes.archive.dto;

import java.time.LocalDate;

public record ArquivoResponse(Long id, String nomeArquivo, LocalDate dataInsercao, String caminhoArquivo, String conteudo) {
}
