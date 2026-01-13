package edu.univ.erp.util;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * A simple reusable PDF exporter for generic text content.
 * 
 * Usage: Pass a filename and list of lines.
 */
public class PDFExporter {

    public static boolean exportText(String fileName, List<String> lines) {

        if (lines == null || lines.isEmpty()) return false;

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream stream = new PDPageContentStream(doc, page);
            int y = 750; // starting height

            stream.beginText();
            stream.setFont(PDType1Font.HELVETICA, 12);
            stream.newLineAtOffset(40, y);

            for (String line : lines) {
                stream.showText(line);
                stream.newLineAtOffset(0, -18); // move down each line

                if (y <= 50) { // create new page if near bottom
                    stream.endText();
                    stream.close();

                    page = new PDPage();
                    doc.addPage(page);
                    stream = new PDPageContentStream(doc, page);

                    y = 750;
                    stream.beginText();
                    stream.setFont(PDType1Font.HELVETICA, 12);
                    stream.newLineAtOffset(40, y);
                }
                y -= 18;
            }

            stream.endText();
            stream.close();

            doc.save(new File(fileName));
            System.out.println("PDF Saved: " + fileName);

            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

