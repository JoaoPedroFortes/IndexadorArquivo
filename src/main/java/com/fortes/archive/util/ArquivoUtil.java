package com.fortes.archive.util;

import com.fortes.archive.entity.Arquivo;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.text.Normalizer;
import java.time.LocalDate;

public class ArquivoUtil {


    /**
     * Escreve o arquivo no caminho informado
     * @param caminho
     * @param multipartFile
     * @return
     * @throws Exception
     */
    public static String escreverAquivo(String caminho, MultipartFile multipartFile) throws Exception {
        File diretorio = new File(caminho);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }

        File destino = new File(diretorio, multipartFile.getOriginalFilename());

        multipartFile.transferTo(destino);

        return destino.getAbsolutePath();
    }

    /**
     * Transform de File no Objeto Arquivo
     * @param caminho
     * @param multipartFile
     * @return
     */
    public static Arquivo createArquivoFromMultipartFile(String caminho, MultipartFile multipartFile) {
        Arquivo arquivo = new Arquivo();
        arquivo.setNome(multipartFile.getOriginalFilename());
        arquivo.setExtensao(multipartFile.getContentType());
        arquivo.setCaminho(caminho);
        arquivo.setDataInsercao(LocalDate.now());
        return arquivo;
    }

    /**
     * Normaliza o texto para busca, removendo acentos e aplicando o operador & entre espaços para uma busca combinada
     * @param conteudo
     * @return
     */
    public static String prepararConteudoParaBuscaTsQuery(String conteudo) {
        if (conteudo == null) return null;

        String normalized = Normalizer.normalize(conteudo, Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{M}", "");
        normalized = normalized.replace("~", "");
        normalized = normalized.replaceAll("[^\\p{Alnum}\\s]", " ");
        normalized = normalized.replaceAll("\\s+", " ").trim();


        normalized = normalized.replaceAll(" ", " & ");

        return normalized;
    }
}
