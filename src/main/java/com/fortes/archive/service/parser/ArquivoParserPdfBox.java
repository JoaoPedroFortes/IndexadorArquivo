package com.fortes.archive.service.parser;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
@Qualifier("PDF box")
public class ArquivoParserPdfBox implements ArquivoParserStrategy {

    public String parse(File file) throws Exception {

        PDDocument document = Loader.loadPDF(new RandomAccessReadBufferedFile(file));

        PDFTextStripper pdfStripper = new PDFTextStripper();
        String extractedText = pdfStripper.getText(document);

        System.out.println("Extracted Text:\n" + extractedText);

        document.close();

        return extractedText;
    }
}
