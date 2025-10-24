package com.fortes.archive.dto;

import org.springframework.web.multipart.MultipartFile;

public record ArquivoRequest(MultipartFile file, String caminhoArquivo) {
}
