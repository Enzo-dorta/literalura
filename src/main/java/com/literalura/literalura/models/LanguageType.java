package com.literalura.literalura.models;

public enum LanguageType {

    pt,
    en,
    es,
    fr;

    public static LanguageType fromString(String texto){
        for(LanguageType idioma : LanguageType.values()){
            if(idioma.name().equalsIgnoreCase(texto)){
                return idioma;
            }
        }
        throw new IllegalArgumentException("Idioma inválido");
    }
}