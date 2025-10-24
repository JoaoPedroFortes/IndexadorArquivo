package com.fortes.archive.service;

import com.fortes.archive.dto.ArquivoRequest;
import com.fortes.archive.dto.ArquivoResponse;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public interface ArquivoService {


    ArquivoResponse indexarArquivo(ArquivoRequest arquivoRequest) throws Exception;
    String processarArquivo(File file, String extensao) throws Exception;
    List<ArquivoResponse> getAllByConteudo(String conteudo);
}
