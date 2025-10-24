package com.fortes.archive.controller;


import com.fortes.archive.dto.ArquivoRequest;
import com.fortes.archive.dto.ArquivoResponse;
import com.fortes.archive.service.ArquivoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequestMapping("/api/arquivo")
@RestController
public class ArquivoController {


    private ArquivoService arquivoService;

    public ArquivoController(ArquivoService arquivoService) {
        this.arquivoService = arquivoService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ArquivoResponse> indexarArquivo(@RequestParam("caminho") String caminho, @RequestParam("file") MultipartFile file) {
        try{
            ArquivoResponse arquivoResponse = arquivoService.indexarArquivo(new ArquivoRequest(file, caminho));
            return ResponseEntity.ok().body(arquivoResponse);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping(value = "/by-conteudo")
    public ResponseEntity<List<ArquivoResponse>> getAllByConteudo(@RequestParam("conteudo") String conteudo) {
        try{
            List<ArquivoResponse>  listaRetorno = arquivoService.getAllByConteudo(conteudo);
            if(listaRetorno.isEmpty()){
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok().body(listaRetorno);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
