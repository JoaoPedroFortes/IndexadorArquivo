package com.fortes.archive.entity.enums;

public enum MediaTypeEnum {

    APPLICATION_PDF("application/pdf");

    private  String extensao;

    private MediaTypeEnum(String extensao) {
        this.extensao = extensao.toLowerCase();
    }

    public String getExtensao() {
        return extensao;
    }
}
