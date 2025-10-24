package com.fortes.archive.service.impl;

import com.fortes.archive.dto.ArquivoRequest;
import com.fortes.archive.dto.ArquivoResponse;
import com.fortes.archive.entity.Arquivo;
import com.fortes.archive.repository.ArquivoRepository;
import com.fortes.archive.service.ArquivoService;
import com.fortes.archive.service.parser.ArquivoParserFactory;
import com.fortes.archive.util.ArquivoUtil;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import static com.fortes.archive.util.ArquivoUtil.prepararConteudoParaBuscaTsQuery;

@Service
public class ArquivoServiceImpl implements ArquivoService {


    ArquivoRepository arquivoRepository;
    ArquivoParserFactory arquivoParserFactory;

    public ArquivoServiceImpl(ArquivoRepository arquivoRepository, ArquivoParserFactory arquivoParserFactory) {
        this.arquivoRepository = arquivoRepository;
        this.arquivoParserFactory = arquivoParserFactory;
    }


    @Override
    public ArquivoResponse indexarArquivo(ArquivoRequest arquivoRequest) throws Exception {
        String caminhoArquivo = ArquivoUtil.escreverAquivo(arquivoRequest.caminhoArquivo(), arquivoRequest.file());
        String conteudoTexto = processarArquivo(new File(caminhoArquivo), arquivoRequest.file().getContentType());

        Arquivo arquivo = ArquivoUtil.createArquivoFromMultipartFile(caminhoArquivo, arquivoRequest.file());
        arquivo.setConteudo(conteudoTexto);
        arquivo = arquivoRepository.save(arquivo);
        return new ArquivoResponse(arquivo.getId(), arquivoRequest.file().getOriginalFilename(), LocalDate.now(), caminhoArquivo, conteudoTexto);
    }

    @Override
    public String processarArquivo(File file, String extensao) throws Exception {
        var parser = arquivoParserFactory.getParser(extensao);
        return parser.parse(file);
    }


    @Override
    public List<ArquivoResponse> getAllByConteudo(String conteudo) {
        var listaArquivo = this.arquivoRepository.getAllByPlainText(prepararConteudoParaBuscaTsQuery(conteudo));
        if(listaArquivo == null || listaArquivo.isEmpty()){
            return List.of();
        }
        return listaArquivo.stream().map(arquivo -> new ArquivoResponse(arquivo.getId(), arquivo.getNome(), arquivo.getDataInsercao(), arquivo.getCaminho(), null)).toList();
    }


}
